/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tp4.poo;

/**
 *
 * @author Martin
 */
public class TP4POO {

    public static void main(String[] args) {
        
        Empleado e1 = new Empleado(100, "Ana Pérez", "Gerente", 50000);
        Empleado e2 = new Empleado(101, "Luis Gómez", "Analista", 35000);
        
        //id automático y salario por defecto
        Empleado e3 = new Empleado("Carla Márquez", "Asistente");
        Empleado e4 = new Empleado("Jorge Díaz", "Desarrollador");
        
        // Actualizar salario con porcentaje
        e1.actualizarSalario(10);  
        e3.actualizarSalario(5);   

        // Actualizar salario con cantidad fija
        e2.actualizarSalario(2000);  
        e4.actualizarSalario(1500);  

        
        System.out.println(e1);
        System.out.println(e2);
        System.out.println(e3);
        System.out.println(e4);

        
        System.out.println("Total de empleados creados: " + Empleado.mostrarTotalEmpleados());
    }
}

    
