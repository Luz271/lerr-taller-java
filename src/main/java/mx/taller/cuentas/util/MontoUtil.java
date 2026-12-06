package mx.taller.cuentas.util;
//ciclo 9
import java.math.BigDecimal;
import mx.taller.cuentas.exception.MontoInvalidoException;

public final class MontoUtil {

    private MontoUtil() {
        // Constructor privado para que nadie instancie esta clase de utilidad
    }

    public static void validarPositivo(BigDecimal monto) {
        if (monto == null || monto.compareTo(BigDecimal.ZERO) <= 0) {
            throw new MontoInvalidoException("El monto debe ser mayor a cero");
        }
    }

    
}
