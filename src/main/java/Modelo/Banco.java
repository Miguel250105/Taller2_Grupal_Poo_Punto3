/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public class Banco {

    private String nombre;
    private int cantidad;
    private Cuenta[] cuentas;
   

    public Banco(String nombre) {
        
        this.nombre = nombre;
        this.cuentas = new Cuenta[10];
        this.cantidad = 0;
    }

    public void agregarCuenta(Cuenta cuenta) {
        
        if (cantidad < cuentas.length) {
            
            cuentas[cantidad] = cuenta;
            cantidad++;
        }
    }

    public void mostrarCuentas() {
        
        System.out.println(nombre);
        
        for (int i = 0; i < cantidad; i++) {
            
            System.out.println(cuentas[i].getDatos());
        }
    }
}
