package mx.taller.cuentas.model;

import mx.taller.cuentas.enums.EstatusCuenta;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;
import mx.taller.cuentas.exception.SaldoInsuficienteException;
import mx.taller.cuentas.exception.DatoInvalidoException;
import mx.taller.cuentas.exception.MontoInvalidoException;
import mx.taller.cuentas.util.MontoUtil;
import mx.taller.cuentas.exception.CuentaBloqueadaException;

@Getter
public class Cuenta {
    @Setter
    private Long id;
    private String numero;
    private String nombre;
    private BigDecimal saldo;
    private EstatusCuenta estatus;

    // Ciclo 1: crea una cuenta con número, titular y saldo inicial en cero
    public Cuenta(String numero, String nombre) {
        this.numero = numero;
        crearTitular(nombre);
        this.saldo = BigDecimal.ZERO;
        this.estatus = EstatusCuenta.ACTIVA;//ciclo 9
    }

    // Ciclo 2: Crear titular si es null o vacío 
    public void crearTitular(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new DatoInvalidoException("El titular no puede ser vacío o nulo");
        }
        this.nombre = nombre;
    }

    // Ciclo 3: Saldo Inicial Negativo
    public Cuenta(String numero, String nombre, BigDecimal saldoInicial) {
        this.numero = numero;
        crearTitular(nombre);

        if (saldoInicial == null || saldoInicial.compareTo(BigDecimal.ZERO) < 0) {
            throw new MontoInvalidoException("El Saldo Inicial es negativo ");
        }
        this.saldo = saldoInicial;
        this.estatus = EstatusCuenta.ACTIVA;
    }

  // Ciclo 4, 5 y 12: Abonar monto a la cuenta
public void abonar(BigDecimal monto) {
    if (this.estatus == EstatusCuenta.BLOQUEADA) {
        throw new CuentaBloqueadaException("La cuenta está bloqueada");
    }
    MontoUtil.validarPositivo(monto);
    this.saldo = this.saldo.add(monto);
}

    // Ciclo 6, 7 y 8: Cargar monto a la cuenta
    public void cargar(BigDecimal monto) {
        validarMontoPositivo(monto);
        if (saldo.compareTo(monto) < 0) {
            throw new SaldoInsuficienteException("El saldo es insuficiente");
        }
        saldo = saldo.subtract(monto);
    }

    // Refactor Ciclo 7: Validación reutilizable para abonar y cargar
    private void validarMontoPositivo(BigDecimal monto) {
        if (monto == null || monto.compareTo(BigDecimal.ZERO) <= 0) {
            throw new MontoInvalidoException("El monto debe ser mayor a cero");
        }
        MontoUtil.validarPositivo(monto);
    }
     //ciclo 10: Método para bloquear la cuenta
    public void bloquear() {
        this.estatus = EstatusCuenta.BLOQUEADA;
    }
    
    //ciclo 11: Método para desbloquear la cuenta
    public void desbloquear() {
        this.estatus = EstatusCuenta.ACTIVA;
    }
}