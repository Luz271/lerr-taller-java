package mx.taller.cuentas.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import mx.taller.cuentas.exception.DatoInvalidoException;
import mx.taller.cuentas.exception.SaldoInsuficienteException; // Corregido: exception
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CuentaTest {
    private Cuenta cuenta;

    @BeforeEach
    public void preparar() {
        cuenta = new Cuenta("1000000000", "Rocio Juárez");
    }

    @Test
    @DisplayName("Ciclo 1: guarda el número de cuenta, titular y saldo inicial y su ID es null")
    public void crearCreada() {
        //Guarda número de cuenta, titular y saldo inicial para futuras verificaciones
        String numero = cuenta.getNumero();
        String nombre = cuenta.getNombre();
        BigDecimal saldo = cuenta.getSaldo();   


        org.junit.jupiter.api.Assertions.assertAll(
                () -> assertEquals("1000000000", numero),
                () -> assertEquals("Rocio Juárez", nombre),
                () -> assertEquals(0, saldo.compareTo(new BigDecimal("100.00")))
        );


    }

    @Test
    @DisplayName("Ciclo 8 R3: cargar más del saldo disponible lanza SaldoInsuficienteException y no cambia el saldo")
    public void cargarMasQueElSaldoEsInsuficiente() {
        assertThrows(SaldoInsuficienteException.class, () -> {
            cuenta.cargar(new BigDecimal("100.01"));
        });

        // Se verifica AFUERA que el saldo siguió intacto en 100.00
        assertEquals(0, new BigDecimal("100.00").compareTo(cuenta.getSaldo()));
    }

        @Test 
    @DisplayName("Ciclo 2:Titular vacio o nullo para dato invalido")
    //Verifica cunado el titular es vacío o nulo
    public void titularVacioNull() {
        assertThrows(
                DatoInvalidoException.class,
                () -> new Cuenta("1000000000", "  ")
        );


        assertThrows(
                DatoInvalidoException.class,
                () -> new Cuenta("1000000000", null)
        );
    }
}