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

public class CuentaTestUnitario {
    
 @Test
    public void testConsignarSimple() {
        Cuenta cuenta = new Cuenta("100", "Prueba", "01/01/2025", 1000.0);
        cuenta.consignar(500.0);
        assertEquals(1500.0, cuenta.getSaldo(), 0.001);
    }

    @Test
    public void testConsignarConDescripcion() {
        Cuenta cuenta = new Cuenta("101", "Prueba2", "02/01/2025", 2000.0);
        cuenta.consignar(300.0, "efectivo");
        assertEquals(2300.0, cuenta.getSaldo(), 0.001);

        // probar otra descripción
        cuenta.consignar(200.0, "transferencia");
        assertEquals(2500.0, cuenta.getSaldo(), 0.001);
    }

    @Test
    public void testRetirarExitoso() {
        Cuenta cuenta = new Cuenta("102", "Prueba3", "03/01/2025", 1500.0);
        boolean exito = cuenta.retirar(500.0);
        assertTrue(exito);
        assertEquals(1000.0, cuenta.getSaldo(), 0.001);
    }

    @Test
    public void testRetirarInsuficiente() {
        Cuenta cuenta = new Cuenta("103", "Prueba4", "04/01/2025", 400.0);
        boolean exito = cuenta.retirar(1000.0);
        assertFalse(exito);
        assertEquals(400.0, cuenta.getSaldo(), 0.001);
    }

    @Test
    public void testGetDatosFormatoBasico() {
        Cuenta cuenta = new Cuenta("104", "Informes", "05/01/2025", 800.0);
        String datos = cuenta.getDatos();
        assertTrue(datos.contains("Numero: 104"));
        assertTrue(datos.contains("Titular: Informes"));
        assertTrue(datos.contains("Saldo: $800.0"));
    }
    
}
