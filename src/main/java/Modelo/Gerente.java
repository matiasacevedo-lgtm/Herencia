/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author matias.acevedo
 */
public class Gerente extends Empleado {
    private double bono;

    public Gerente(double bono, String Nombre, double SalarioBase) {
        super(Nombre, SalarioBase);
        this.bono = bono;
    }
    @Override
    public double calcularPago(){
        return SalarioBase + bono;
    }
    
}
