/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Vista;

/**
 *
 * @author matias.acevedo
 */
import Modelo.Empleado;
import Modelo.Gerente;
import Controlador.ControladorNomina;

public class Main {

    public static void main(String[] args) {
        System.out.println("Aprendiendo Herencia");
        ControladorNomina control = new ControladorNomina();
        
        control.registrarEmpleados(new Empleado("Matias Acevedo",5000));
        control.registrarEmpleados(new Gerente(600,"Matias Acevedo2",5000));
        
        System.out.println("==== Lista de pagos ====");
        for (Empleado emp : control.obtenerLista()){
        System.out.println("Nombre:"+emp.getNombre());
        System.out.println("Nombre:"+emp.calcularPago());
        System.out.println("---------------------------");
        
        
        
        System.out.println("=prueba de sobrecarga=");
        Empleado busqueda1=control.buscar("Matias Acevedo");
        Empleado busqueda2=control.buscar(1);
        
        System.out.println("=prueba de sobrecarga busquedad por nombre:"+ (busqueda1!=null? busqueda1.getNombre():"no existe"));
        System.out.println("=prueba de sobrecarga busquedad por nombre:"+ (busqueda1!=null? busqueda1.getNombre():"no existe"));
        }
        
        
    }
    
}
