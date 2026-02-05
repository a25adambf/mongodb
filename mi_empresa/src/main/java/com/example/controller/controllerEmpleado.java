package com.example.controller;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

import org.bson.Document;
import org.bson.conversions.Bson;

import com.example.MongoProvider;
import com.example.model.Empleado;
import com.mongodb.client.FindIterable;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;

public class controllerEmpleado {

    public void anhadirEmpleado(Empleado empleado) {

        try {
            MongoProvider mp = MongoProvider.getInstance();

            Document document = new Document("Emp_no", empleado.getNumEmp())
                    .append("nombre", empleado.getNombre())
                    .append("dept", empleado.getDept())
                    .append("salario", empleado.getSalario())
                    .append("fechaalta", empleado.getFechaAlta());

            if (empleado.getOficio() != null) {
                document.append("oficio", empleado.getOficio());
            }

            if (empleado.getComision() != -1) {
                document.append("comision", empleado.getComision());
            }

            mp.getCollection("empleados").insertOne(document);

        } catch (Exception e) {
            System.out.println("Error al añadir un empleado " + e.getMessage());
        }
    }

    public void modificaNombre(Empleado empleado) {

        try {
            MongoProvider mp = MongoProvider.getInstance();

            mp.getCollection("empleados").updateOne(new Document("Emp_no", empleado.getNumEmp()),
                    new Document("nombre", empleado.getNombre()));

        } catch (Exception e) {
            System.out.println("Error al modificar nombre " + e.getMessage());
        }
    }

    public void modificaDept(Empleado empleado) {

        try {

            MongoProvider mp = MongoProvider.getInstance();

            mp.getCollection("empleados").updateOne(new Document("Emp_no", empleado.getNumEmp()),
                    new Document("dept", empleado.getDept()));
        } catch (Exception e) {
            System.out.println("Error al modificar departamento " + e.getMessage());
        }
    }

    public void modificaSalario(Empleado empleado) {

        try {

            MongoProvider mp = MongoProvider.getInstance();

            mp.getCollection("empleados").updateOne(new Document("Emp_no", empleado.getNumEmp()),
                    new Document("salario", empleado.getSalario()));
        } catch (Exception e) {
            System.out.println("Error al modificar salario " + e.getMessage());
        }
    }

    public void modificaFecha(Empleado empleado) {

        try {
            MongoProvider mp = MongoProvider.getInstance();

            mp.getCollection("empleados").updateOne(new Document("Emp_no", empleado.getNumEmp()),
                    new Document("fechaalta", empleado.getFechaAlta()));
        } catch (Exception e) {
            System.out.println("Error al modificar fecha " + e.getMessage());
        }
    }

    public void modificaComision(Empleado empleado) {

        try {
            MongoProvider mp = MongoProvider.getInstance();

            mp.getCollection("empleados").updateOne(new Document("Emp_no", empleado.getNumEmp()),
                    new Document("comision", empleado.getComision()));
        } catch (Exception e) {
            System.out.println("Error al modificar comision " + e.getMessage());
        }
    }

    public void eliminarEmpleado(Empleado empleado) {

        try {
            MongoProvider mp = MongoProvider.getInstance();

            mp.getCollection("empleados").deleteOne(new Document("Emp_no", empleado.getNumEmp()));

        } catch (Exception e) {
            System.out.println("Error al eliminar el empleado " + e.getMessage());
        }
    }

    public void mostrarEmpleados() {
        try {
            MongoProvider mg = MongoProvider.getInstance();

            FindIterable<Document> iterDoc = mg.getCollection("empleados").find();
            int i = 1;

            Iterator iterator = iterDoc.iterator();

            while (iterator.hasNext()) {
                System.out.println(iterator.next());
                i++;
            }

        } catch (Exception e) {
            System.out.println("Error al consultar empleados " + e.getMessage());
        }
    }

    public void buscarDepartamento(List<Integer> dept) {

        try {
            MongoProvider mp = MongoProvider.getInstance();

            Bson filter = Filters.in("dept", dept);

            FindIterable<Document> iterDoc = mp.getCollection("empleados").find(filter);

            int i = 1;

            Iterator<Document> iterator = iterDoc.iterator();

            while (iterator.hasNext()) {
                System.out.println(iterator.next());
                i++;
            }

        } catch (Exception e) {
            System.out.println("Error al consular empleados por departamento " + e.getMessage());
        }
    }

    public void buscarSalarioDept(int salario, String oficio) {

        try {
            MongoProvider mp = MongoProvider.getInstance();

            Bson filter = Filters.and(Filters.gt("salario", salario), Filters.eq("oficio", oficio));

            FindIterable<Document> iterDoc = mp.getCollection("empleados").find(filter);

            int i = 1;

            Iterator<Document> iterator = iterDoc.iterator();

            while (iterator.hasNext()) {
                System.out.println(iterator.next());
                i++;
            }

        } catch (Exception e) {
            System.out.println("Error al consultar por salario y departamento " + e.getMessage());

        }
    }

    public void aumentarSalarioAnalistas(int cantidad) {

        try {
            MongoProvider mp = MongoProvider.getInstance();

            Bson filter = Filters.eq("oficio", "analistas");
            Bson update = Updates.inc("salario", cantidad);

            mp.getCollection("empleados").updateMany(filter, update);

        } catch (Exception e) {
            System.out.println("Error al aumentar el salario de los analistas " + e.getMessage());
        }
    }

    public void decrementarComision(int cantidad) {
        try {
            MongoProvider mp = MongoProvider.getInstance();

            Bson filter = Filters.exists("comision", true);
            Bson update = Updates.inc("comision", cantidad);

            mp.getCollection("empleados").updateMany(filter, update);

        } catch (Exception e) {
            System.out.println("Error al decrementar comisión: " + e.getMessage());
        }
    }

    public void mediaSalario() {
        try {
            MongoProvider mp = MongoProvider.getInstance();
            Document resultado = mp.getCollection("empleados").aggregate(
                    List.of(
                            new Document("$group", new Document("_id", null)
                                    .append("salarioMedio", new Document("$avg", "$salario")))))
                    .first(); // Devolve o primeiro resultado e para a búsqueda

            if (resultado != null) {
                System.out.println("Salario medio: " + resultado.getDouble("salarioMedio") + "€");
            }
        } catch (Exception e) {
            System.out.println("Error al calcular media de salario: " + e.getMessage());
        }
    }

    public void infoDept() {

        /* 
        List<Bson> pipeLine = List.of(
            Aggregates.group("$dept",
                Accumulators.sum("numEmpleados",1),
                Accumulators.avg("salarioMedio","$salario"),
                Accumulators.max("salarioMaximo","$salario")
            ));

            mp.getCollection("empleados").aggregate(pipeline).into(lista) --> lista es un arrayList

        */
        


        try {
            MongoProvider mp = MongoProvider.getInstance();
            mp.getCollection("empleados").aggregate(Arrays.asList(
                    new Document("$group",
                            new Document("_id", "$dept")
                                    .append("numEmpleados", new Document("$sum", 1))
                                    .append("salarioMedio", new Document("$avg", "$salario"))
                                    .append("salarioMaximo", new Document("$max", "$salario")))
                        
                        )).forEach(doc -> {
                        System.out.println("Departamento: " + doc.getString("_id"));
                        System.out.println("    Numero empleados: " + doc.getInteger("numEmpleados"));
                        System.out.println("    Salario medio: " + doc.getDouble("salarioMedio"));
                        System.out.println("    Salario máximo: " + doc.getInteger("salarioMaximo"));
                    });
        } catch (Exception e) {
            System.out.println("Error al obtener la información de los departamento " + e.getMessage());
        }
    }


    public void empleadoMayorSalario() {
        try {
            MongoProvider mp = MongoProvider.getInstance();
            List<Document> resultado = mp.getCollection("empleados").aggregate(
                    List.of(
                            new Document("$sort", new Document("salario", -1)),
                            new Document("$limit", 1),
                            new Document("$project", new Document("nombre", 1).append("salario", 1))
                    )
            ).into(new java.util.ArrayList<>());
            
            if (!resultado.isEmpty()) {
                Document empleado = resultado.get(0);
                System.out.println("Empleado con mayor salario: " + empleado.getString("nombre") + 
                        " (" + empleado.getInteger("salario") + "€)");
            }
        } catch (Exception e) {
            System.out.println("Error al buscar empleado con mayor salario: " + e.getMessage());
        }
    }
}
