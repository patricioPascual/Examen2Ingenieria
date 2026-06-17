/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package examen2ingenieria;

import java.time.LocalDate;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

public class AbonadoTest {
    
   
    public static Abonado ciu;
  
    private static int i = 0;

    public AbonadoTest() {
    }

   
    @BeforeClass
    public static void antesDeTodo() {
        ciu = new Abonado("Anonimus", 1212);
        System.out.println("INGRESO de abonado del bien");
    }

    
    @AfterClass
    public static void despuesDeTodo() {
        LocalDate ayer = LocalDate.now().minusDays(1);
        System.out.println(ayer + " - Modem rotos reparados, Abonados Felices");
    }

   
    @Before
    public void setUp() {
        i++;
        System.out.println("--- Iniciando Test Nro: " + i + " ---");
    }

  
    @After
    public void tearDown() {
        System.out.println("---------------------------------");
    }

    
    @Test
    public void testValidarPsw() {
        int contra = 123456;
      
        assertTrue("La contraseña no coincide (Fallo esperado)", ciu.validarIngreso(contra));
    }

  
    @Test
    public void testValidarEmail() {
        String email = "test@correo.com"; 
        
        boolean condicionEmail = email.contains("@") && email.contains(".") && email.length() < 20;
        assertTrue(condicionEmail);
    }

    
    @Test
    public void testTestCambioPass() {
        String newPass = "1234";
        ciu.cambioPassword(newPass);
        
        System.out.println("Cambio realizado. Nueva contraseña cargada: " + ciu.getPassword());
        assertEquals(1234, ciu.getPassword());
    }

 
    @Test(timeout = 30)
    public void testDelay() throws InterruptedException {
        ciu.delay(45);
    }

   
    @Test
    public void testAbonadosDiferentes() {
        Abonado c1 = new Abonado("Pedro", 5555);
        Abonado c2 = new Abonado("Marta", 9999);
        
       
        c1.abonadosDiferentes(c2);
        
      
        assertNotSame("misma persona", c1, c2);
    }
}