package mx.taller.cuentas.exception;

public class ClaveDuplicadaException extends ReglaNegocioException {
    public ClaveDuplicadaException(String mensaje) {
        super(mensaje);
    }
}
