//ciclo 9
package mx.taller.cuentas.util;

import java.math.BigDecimal;
import mx.taller.cuentas.exception.DatoInvalidoException;
import mx.taller.cuentas.exception.MontoInvalidoException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MontoUtilTest {

    @Test
    @DisplayName("Refactor: un monto positivo no lanza ninguna excepción")
    public void montoPositivoNoLanzaNada() {
        assertDoesNotThrow(() -> {
            MontoUtil.validarPositivo(new BigDecimal("10.00"));
        });
    }

    @Test
    @DisplayName("Refactor: cero, negativo o nulo lanzan MontoInvalidoException")
    public void ceroNegativoONuloLanzanExcepcion() {
        assertThrows(MontoInvalidoException.class, () -> {
            MontoUtil.validarPositivo(BigDecimal.ZERO);
        });
        assertThrows(MontoInvalidoException.class, () -> {
            MontoUtil.validarPositivo(new BigDecimal("-1"));
        });
        assertThrows(MontoInvalidoException.class, () -> {
            MontoUtil.validarPositivo(null);
        });
    }

    @Test
    @DisplayName("Refactor: MontoInvalidoException es una DatoInvalidoException")
    public void montoInvalidoEsDatoInvalido() {
        MontoInvalidoException excepcion = new MontoInvalidoException("Monto inválido");
        assertInstanceOf(DatoInvalidoException.class, excepcion);
    }
}