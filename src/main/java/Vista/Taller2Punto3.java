/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Vista;
import Modelo.*;

public class Taller2Punto3 {

    public static void main(String[] args) {
        
        Banco banco = new Banco("Banco Ascenso");

        CuentaAhorros cuenta1 = new CuentaAhorros("A-998", "Liz Arias", "15/02/2025", 3000, 200);
        CuentaCorriente cuenta2 = new CuentaCorriente("C-758", "Daniel Velasco", "22/03/2025", 2000, 100);

        banco.agregarCuenta(cuenta1);
        banco.agregarCuenta(cuenta2);

        cuenta1.consignar(500);
        cuenta1.aplicarInteres();

        cuenta2.retirar(1200, true); 
        cuenta2.consignar(300, "efectivo");

        banco.mostrarCuentas();

        System.out.println("Saldo de Liz: $" + cuenta1.getSaldo());
        System.out.println("Saldo de Daniel: $" + cuenta2.getSaldo());
    }
}
