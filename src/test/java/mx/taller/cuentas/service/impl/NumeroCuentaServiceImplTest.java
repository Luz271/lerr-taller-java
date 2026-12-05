// Mismo paquete que NumeroCuentasServiceImpl para probarlo directamente
package mx.taller.cuentas.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// Clase de prueba unitaria (sin @SpringBootTest porque no levantamos Spring)
public class NumeroCuentaServiceImplTest {

    // Instancia del servicio que vamos a probar
    private NumeroCuentasServiceImpl service;

    // Se ejecuta antes de CADA @Test para crear un servicio limpio con "new"
    @BeforeEach
    public void setUp() {
        service = new NumeroCuentasServiceImpl();
    }

    // Prueba 1: valida el formato de 10 dígitos
    @Test
    public void siguienteTieneDiezDigitos() {
        String numero = service.siguiente();
        // \\d{10} verifica que sean exactamente 10 números del 0 al 9
        assertTrue(numero.matches("\\d{10}"));
    }

    // Prueba 2: valida que dos llamadas seguidas sean distintas y consecutivas
    @Test
    public void llamadasSeguidasSonDistintasYConsecutivas() {
        String primero = service.siguiente();
        String segundo = service.siguiente();

        // Comprueba que no repita el mismo número
        assertNotEquals(primero, segundo);
        // Convierte los String a long para verificar que el segundo sea el primero + 1
        assertEquals(Long.parseLong(primero) + 1, Long.parseLong(segundo));
    }
}