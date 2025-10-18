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


public class CuentaCorrienteTestUnitario {
    
    @Test
    public void testRetiroConSobregiroPermitido() {
        CuentaCorriente cuenta = new CuentaCorriente("005", "Laura", "05/01/2025", 50000, 20000);
        boolean exito = cuenta.retirar(60000, true);
        assertTrue(exito);
        assertEquals(-10000, cuenta.getSaldo(), 0.001);
    }

    @Test
    public void testRetiroExcedeSobregiro() {
        CuentaCorriente cuenta = new CuentaCorriente("006", "Pedro", "06/01/2025", 50000, 10000);
        boolean exito = cuenta.retirar(70000, true);
        assertFalse(exito);
        assertEquals(50000, cuenta.getSaldo(), 0.001);
    }

    @Test
    public void testRetiroSinSobregiro() {
        CuentaCorriente cuenta = new CuentaCorriente("007", "Carla", "07/01/2025", 50000, 20000);
        boolean exito = cuenta.retirar(60000, false);
        assertFalse(exito); // No debe permitir porque el saldo no alcanza
        assertEquals(50000, cuenta.getSaldo(), 0.001);
    }

    @Test
    public void testConsignar() {
        CuentaCorriente cuenta = new CuentaCorriente("008", "Diego", "08/01/2025", 0, 20000);
        cuenta.consignar(40000);
        assertEquals(40000, cuenta.getSaldo(), 0.001);
    }
    
}
