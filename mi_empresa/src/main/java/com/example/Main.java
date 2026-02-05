package com.example;

import java.util.Date;
import java.util.List;

import com.example.controller.controllerEmpleado;
import com.example.model.Empleado;

public class Main {
    
    
    public static void main(String[] args) {

        controllerEmpleado controllerEmpleado = new controllerEmpleado();


        /* 
        Empleado empleado1 = new Empleado(1,"Juan",10,1000,new Date("10/10/1999"));
        
        Empleado empleado2 = new Empleado(2,"Alicia",10,1400,new Date("07/01/2000"),"profesora");

        Empleado empleado3 = new Empleado(3, "María Jesus", 20, 1500, new Date("05/01/2001"),"analista",100);

        Empleado empleado4 = new Empleado(4,"Alberto",30,1100,new Date("15/11/2001"));

        Empleado empleado5 = new Empleado(5, "Fernando", 30, 1400, new Date("20/11/1999"),"analista",200);



        controllerEmpleado.anhadirEmpleado(empleado1);
        controllerEmpleado.anhadirEmpleado(empleado2);
        controllerEmpleado.anhadirEmpleado(empleado3);
        controllerEmpleado.anhadirEmpleado(empleado4);
        controllerEmpleado.anhadirEmpleado(empleado5);
        */


        //List<Integer> dept = List.of(10,20);

        //controllerEmpleado.buscarSalarioDept(1300, "profesora");

        controllerEmpleado.mediaSalario();


        controllerEmpleado.empleadoMayorSalario();




    }
}