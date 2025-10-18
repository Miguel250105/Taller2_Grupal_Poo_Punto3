/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;


public class CuentaCorriente extends Cuenta {

 private double cupoSobregiro;

    public CuentaCorriente(String numero, String nombreTitular, String fechaApertura, double saldo, double cupoSobregiro) {
        super(numero, nombreTitular, fechaApertura, saldo);
        this.cupoSobregiro = cupoSobregiro;
    }

    public boolean retirar(double valor, boolean permitirSobregiro) {
        if (valor <= 0) return false;

        if (permitirSobregiro) {
            
            if (valor <= saldo) {
                saldo -= valor;
                return true;
                
            } else { 
                double necesario = valor - saldo;
                
                if (necesario <= cupoSobregiro) {
                    saldo -= valor;
                    return true;
                    
                } else {
                    return false;
                }
            }
        } else {
            return retirar(valor);
            
        }
    }

    @Override
    public String getDatos() {
        
        return super.getDatos() + " , Tipo: Corriente , Cupo sobregiro: $" + cupoSobregiro;
    }
}
