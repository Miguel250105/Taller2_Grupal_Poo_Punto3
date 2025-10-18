/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;


public class CuentaAhorros extends Cuenta {

 private double interes;

    public CuentaAhorros(String numero, String nombreTitular, String fechaApertura, double saldo, double interes) {
        super(numero, nombreTitular, fechaApertura, saldo);
        this.interes = interes;
    }

    public void aplicarInteres() {
        
        double ganancia = saldo * (interes / 100);
        saldo += ganancia;
    }

    @Override
    public String getDatos() {
        return super.getDatos() + "  Tipo: Ahorros , Interes: " + interes + "%";
    }    
}
