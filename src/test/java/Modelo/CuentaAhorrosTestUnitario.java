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



public class CuentaAhorrosTestUnitario {
    
@Test
    public void testConsignar() {
        CuentaAhorros cuenta = new CuentaAhorros("001", "Miguel", "01/01/2025", 100000, 5);
        cuenta.consignar(50000);
        assertEquals(150000, cuenta.getSaldo(), 0.001);
    }

    @Test
    public void testRetirar() {
        CuentaAhorros cuenta = new CuentaAhorros("002", "Juan", "02/01/2025", 100000, 4);
        boolean exito = cuenta.retirar(40000);
        assertTrue(exito);
        assertEquals(60000, cuenta.getSaldo(), 0.001);
    }

    @Test
    public void testAplicarInteres() {
        CuentaAhorros cuenta = new CuentaAhorros("003", "Ana", "03/01/2025", 100000, 10);
        cuenta.aplicarInteres();
        assertEquals(110000, cuenta.getSaldo(), 0.001);
    }

    @Test
    public void testRetiroExcesivo() {
        CuentaAhorros cuenta = new CuentaAhorros("004", "Luis", "04/01/2025", 50000, 3);
        boolean exito = cuenta.retirar(60000);
        assertFalse(exito);
        assertEquals(50000, cuenta.getSaldo(), 0.001);
    }
}
