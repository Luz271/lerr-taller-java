// Paquete donde vive esta prueba de contexto (un nivel arriba de Impl)
package mx.taller.cuentas.service;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

// Importamos la implementación concreta solo para comprobar el tipo de instancia
import mx.taller.cuentas.service.Impl.NumeroCuentasServiceImpl;

// @SpringBootTest levanta el contexto completo de Spring Boot antes de correr las pruebas
@SpringBootTest
public class NumeroCuentaServiceContextTest {

    // Atributo donde guardaremos el bean inyectado por Spring
    private final NumeroCuentaService service;

    // JUnit 5 exige @Autowired explícito en el constructor de las clases de prueba
    @Autowired
    public NumeroCuentaServiceContextTest(NumeroCuentaService service) {
        this.service = service;
    }

    // Prueba 1: valida que Spring haya creado el bean y sea de la clase esperada
    @Test
    public void beanExisteYEsImplementacionCorrecta() {
        assertNotNull(service);
        assertInstanceOf(NumeroCuentasServiceImpl.class, service);
    }

    // Prueba 2: valida que el bean gestionado por Spring genere 10 dígitos
    @Test
    public void beanDevuelveDiezDigitos() {
        String numero = service.siguiente();
        assertTrue(numero.matches("\\d{10}"));
    }
}