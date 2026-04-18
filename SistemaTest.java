import static org.junit.Assert.*;
import org.junit.Test;

public class SistemaTest {

    GestionSistema sistema = new GestionSistema();

    // Prueba 1: Validar ID correcto (Límite superior 10)
    @Test
    public void testIDValido() {
        assertTrue("El ID 'USER123456' debería ser válido", 
                   sistema.validarIDUsuario("USER123456"));
    }

    // Prueba 2: Validar fallo de ID (DEF-01: Exceso de caracteres)
    @Test
    public void testIDInvalidoPorLongitud() {
        assertFalse("Un ID de 11 caracteres debe fallar", 
                    sistema.validarIDUsuario("ABCDE123456"));
    }

    // Prueba 3: Validar Clave correcta (Rango 4-8)
    @Test
    public void testClaveValida() {
        assertTrue("La clave '12345' debería ser válida", 
                   sistema.validarClave("12345"));
    }

    // Prueba 4: Validar Clave corta (Fallo)
    @Test
    public void testClaveInvalidaCorta() {
        assertFalse("Clave de 3 caracteres debe ser inválida", 
                    sistema.validarClave("123"));
    }

    // Prueba 5: Corregir DEF-02 (Cálculo de liquidación)
    @Test
    public void testCalculoLiquidacionCorrecto() {
        double base = 500.0;
        double notaCredito = 50.0;
        double esperado = 450.0; // 500 - 50
        
        assertEquals("La compensación debe restarse del total", 
                     esperado, sistema.calcularLiquidacionFinal(base, notaCredito), 0.001);
    }
}