package mx.taller.cuentas.model;
import java.math.BigDecimal;

import mx.taller.cuentas.exception.SaldoInsuficienteException;
import lombok.*;

@Getter
public class Cuenta {
    @Setter 
    private Long id;
    private String numero;
    private BigDecimal saldo;

    public Cuenta(String numero, String nombre, BigDecimal saldo) {
        this.numero = numero;
        this.saldo = saldo;
    }

    public void cargar(BigDecimal monto) {
        // COMENTA ESTAS 3 LÍNEAS PARA QUE FALLE EN ROJO:
        // if(saldo.compareTo(monto) < 0) {
        //     throw new SaldoInsuficienteException("Saldo insuficiente");
        // }
        saldo = saldo.subtract(monto);
    }
}