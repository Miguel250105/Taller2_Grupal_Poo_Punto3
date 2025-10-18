/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package Modelo;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;


public class BancoTestIntegracion {
    
    @Test
    public void testAgregarYMostrarCuentas() {
        
        Banco banco = new Banco("Banco UAO");

        CuentaAhorros ahorros = new CuentaAhorros("009", "Miguel", "09/01/2025", 100000, 5);
        CuentaCorriente corriente = new CuentaCorriente("010", "Laura", "09/01/2025", 20000, 30000);

        banco.agregarCuenta(ahorros);
        banco.agregarCuenta(corriente);

        assertNotNull(banco);
        assertEquals(100000.0, ahorros.getSaldo(), 0.001);
        assertEquals(20000.0, corriente.getSaldo(), 0.001);
    }

    @Test
    public void testFlujoCompleto() {
        
        Banco banco = new Banco("Banco Central");

        CuentaAhorros ahorros = new CuentaAhorros("011", "Ana", "10/01/2025", 100000, 10);
        CuentaCorriente corriente = new CuentaCorriente("012", "Carlos", "10/01/2025", 50000, 20000);

        banco.agregarCuenta(ahorros);
        banco.agregarCuenta(corriente);

        ahorros.retirar(20000);
        corriente.retirar(60000, true);
        corriente.consignar(10000);

        assertEquals(80000.0, ahorros.getSaldo(), 0.001);
        
        assertEquals(0.0, corriente.getSaldo(), 0.001);
    }
}

