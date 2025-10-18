/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;


public class Cuenta {

    protected String numero;
    protected String nombreTitular;
    protected String fechaApertura;
    protected double saldo;

    public Cuenta(String numero, String nombreTitular, String fechaApertura, double saldo) {
        
        this.numero = numero;
        this.nombreTitular = nombreTitular;
        this.fechaApertura = fechaApertura;
        this.saldo = saldo;
    }

    public void consignar(double valor) {
        
        if (valor > 0) {
            saldo += valor;
        }
    }

    public void consignar(double valor, String descripcion) {
        
        if (valor > 0) {
            
            if (descripcion.equalsIgnoreCase("efectivo")) {
                
                saldo += valor;
                
            } else if (descripcion.equalsIgnoreCase("transferencia")) {
                
                saldo += valor;
                
            } else {
                saldo += valor;
            }
        }
    }

    public boolean retirar(double valor) {
        
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            return true;
            
        } else {
            return false;
        }
    }

    public double getSaldo() {
        return saldo;
    }

    public String getDatos() {
        return "Numero: " + numero + ", Titular: " + nombreTitular + ", Fecha apertura: " 
               + fechaApertura + ", Saldo: $" + saldo;
    }
}
