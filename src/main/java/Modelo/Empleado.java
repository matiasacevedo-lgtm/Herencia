/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author matias.acevedo
 */
public class Empleado {
    protected String Nombre;
    protected double SalarioBase;

    public Empleado(String Nombre, double SalarioBase) {
        this.Nombre = Nombre;
        this.SalarioBase = SalarioBase;
    }
    
    public double calcularPago(){
        return SalarioBase;
    }

    public String getNombre() {
        return Nombre;
    }
    
}

