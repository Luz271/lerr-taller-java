package mx.taller.cuentas.model;

import mx.taller.cuentas.enums.EstatusCuenta;
import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import mx.taller.cuentas.exception.CuentaBloqueadaException;
import mx.taller.cuentas.exception.DatoInvalidoException;
import mx.taller.cuentas.exception.MontoInvalidoException;
import mx.taller.cuentas.exception.SaldoInsuficienteException;
import mx.taller.cuentas.util.MontoUtil;

@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Getter
@Table(name = "cuenta")
public class Cuenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter
    private Long id;

    @Column(name = "numero", unique = true)
    private String numero;

    @Column(name = "titular", length = 100)
    private String titular;

    @Column(name = "saldo", precision = 15, scale = 2)
    private BigDecimal saldo;

    @Column(name = "estatus")
    @Enumerated(EnumType.STRING)
    private EstatusCuenta estatus;

    public String getNombre() {
        return this.titular;
    }

    // Ciclo 1: crea una cuenta con número, titular y saldo inicial en cero
    public Cuenta(String numero, String nombre) {
        this.numero = numero;
        crearTitular(nombre);
        this.saldo = BigDecimal.ZERO;
        this.estatus = EstatusCuenta.ACTIVA; // ciclo 9
    }

    // Ciclo 2: Crear titular si es null o vacío
    public void crearTitular(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new DatoInvalidoException("El titular no puede ser vacío o nulo");
        }
        this.titular = nombre;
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

    // Ciclo 6, 7, 8 y 13: Cargar monto a la cuenta
    public void cargar(BigDecimal monto) {
        if (this.estatus == EstatusCuenta.BLOQUEADA) {
            throw new CuentaBloqueadaException("La cuenta está bloqueada");
        }
        MontoUtil.validarPositivo(monto);
        if (saldo.compareTo(monto) < 0) {
            throw new SaldoInsuficienteException("El saldo es insuficiente");
        }
        saldo = saldo.subtract(monto);
    }

    // Ciclo 10
    public void bloquear() {
        this.estatus = EstatusCuenta.BLOQUEADA;
    }

    // Ciclo 11
    public void desbloquear() {
        this.estatus = EstatusCuenta.ACTIVA;
    }

    // Ciclo 14: Actualizar titular
    public void actualizarTitular(String nombre) {
        crearTitular(nombre);
    }
}