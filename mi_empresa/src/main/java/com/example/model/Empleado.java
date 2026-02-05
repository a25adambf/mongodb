package com.example.model;

import java.util.Date;

public class Empleado {

    int numEmp;
    String nombre;
    int dept;
    int salario;
    Date fechaAlta;
    String oficio;
    int comision;
    
    
    
    
    public Empleado(int numEmp, String nombre, int dept, int salario, Date fechaAlta) {
        this.numEmp = numEmp;
        this.nombre = nombre;
        this.dept = dept;
        this.salario = salario;
        this.fechaAlta = fechaAlta;
        this.comision = -1;
    }



    public Empleado(int numEmp,String nombre, int dept, int salario, Date fechaAlta, String oficio, int comision) {
        this.numEmp = numEmp;
        this.nombre = nombre;
        this.dept = dept;
        this.salario = salario;
        this.fechaAlta = fechaAlta;
        this.oficio = oficio;
        this.comision = comision;
    }



    public Empleado(int numEmp, String nombre, int dept, int salario, Date fechaAlta, String oficio) {
        this.numEmp = numEmp;
        this.nombre = nombre;
        this.dept = dept;
        this.salario = salario;
        this.fechaAlta = fechaAlta;
        this.oficio = oficio;
        this.comision = -1;
    }


    public int getNumEmp() {
        return numEmp;
    }

    public void setNumEmp(int numEmp) {
        this.numEmp = numEmp;
    }

    public String getNombre() {
        return nombre;
    }



    public void setNombre(String nombre) {
        this.nombre = nombre;
    }



    public int getDept() {
        return dept;
    }



    public void setDept(int dept) {
        this.dept = dept;
    }



    public int getSalario() {
        return salario;
    }



    public void setSalario(int salario) {
        this.salario = salario;
    }



    public Date getFechaAlta() {
        return fechaAlta;
    }



    public void setFechaAlta(Date fechaAlta) {
        this.fechaAlta = fechaAlta;
    }



    public String getOficio() {
        return oficio;
    }



    public void setOficio(String oficio) {
        this.oficio = oficio;
    }



    public int getComision() {
        return comision;
    }



    public void setComision(int comision) {

        if (comision < 0) {
            this.comision = -1;
        } else this.comision = comision;
        
    }



    @Override
    public String toString() {

        String empleado = "Empleado [numero empleado=" + numEmp + ", nombre=" + nombre + ", dept=" + dept + ", salario=" + salario + ", fechaAlta=" + fechaAlta
                + ", oficio=" + oficio + ", comision=" + comision + "]";

        if (comision == -1) {
            empleado = "Empleado [numero empleado=" + numEmp + ", nombre=" + nombre + ", dept=" + dept + ", salario=" + salario + ", fechaAlta=" + fechaAlta
                + ", oficio=" + oficio +"]";
        }

        return empleado;
    }


    
    
    
    
}
