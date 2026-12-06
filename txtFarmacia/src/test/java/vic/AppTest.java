package vic;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;

/**
 * Unit test for simple App.
 */
public class AppTest 
    extends TestCase
{
    public void testCuadrado_Caso1(){
        App app = new App();
        // Caso 1:  cuadrado 2 = 4
        int caso1Valor = 2;
        int caso1ResEsp = 4;
        int caso1Res = app.Cuadrado(caso1Valor);
        assertEquals("El cuadrado de 2 es 4",caso1ResEsp, caso1Res);
    }

    public void testCuadrado_Caso2(){
        App app = new App();
        // Caso 2:  cuadrado 6 = 36
        int caso2Valor = 6;
        int caso2ResEsp = 36;
        int caso2Res = app.Cuadrado(caso2Valor);
        assertEquals("El cuadrado de 6 es 36",caso2ResEsp,caso2Res);
    }
}
