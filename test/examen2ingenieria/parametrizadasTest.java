/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package examen2ingenieria;

import java.util.Arrays;
import java.util.Collection;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.junit.runners.Parameterized.Parameters;

/**
 *
 * @author patri
 */
@RunWith(value = Parameterized.class)
public class parametrizadasTest {

    private final String emailAProbar;
    private final String resultadoEsperadoStr; 
  private final String casoPrueba;
   
    public parametrizadasTest(String emailAProbar, String resultadoEsperadoStr,String casoPrueba) {
        this.emailAProbar = emailAProbar;
        this.resultadoEsperadoStr = resultadoEsperadoStr;
        this.casoPrueba = casoPrueba;
    }
    
   
    @Parameters
    public static Collection<Object[]> tomarDatos() {
      
        return Arrays.asList(new Object[][] {
            { "juan@web.com", "true", "Caso Valido" },
            { "sinAtributo.com", "false", "Falta Arroba" },
            { "marta@web", "false", "Falta Punto" },
            { "mailLarguisimoQueSuperaLosVeinte@test.com", "false", "Excede Longitud" }
        });
    }
    
    @BeforeClass
    public static void setUpClass() {
        
        System.out.println("=== INICIANDO PRUEBAS PARAMETRIZADAS ===");
    }
    
    @AfterClass
    public static void tearDownClass() {
        System.out.println("=== FIN DE PRUEBAS PARAMETRIZADAS ===");
    }
    
    @Before
    public void setUp() {
       
    }
    
    @After
    public void tearDown() {
      
    }

    
    @Test
    public void testValidarEmail() {
        boolean resultadoReal = emailAProbar.contains("@") && emailAProbar.contains(".") && emailAProbar.length() < 20;
        boolean resultadoEsperado = Boolean.parseBoolean(resultadoEsperadoStr);
        
        System.out.println("Evaluando Parametrizado: " + casoPrueba + " -> " + emailAProbar);
        assertEquals(resultadoEsperado, resultadoReal);
    }
}
