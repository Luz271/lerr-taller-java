package mx.taller.cuentas.model;
import java.math.BigDecimal;

import mx.taller.cuentas.exception.SaldoInsuficienteException;
import mx.taller.cuentas.model.Cuenta;
import lombok.*;

@Getter
public class Cuenta {
    @Setter 
    private Long id;
    private String numero;
    private BigDecimal saldo;
    private String nombre;

    public Cuenta(String numero, String nombre, BigDecimal saldo) {
        this.numero = numero;
        this.saldo = saldo;
        this.nombre = nombre;
    }

    public void cargar(BigDecimal monto) {
        if(saldo.compareTo(monto) < 0) {
            throw new SaldoInsuficienteException("Saldo insuficiente");
        }
        saldo = saldo.subtract(monto);
    }
}

