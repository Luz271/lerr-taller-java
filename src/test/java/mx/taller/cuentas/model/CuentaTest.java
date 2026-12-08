package mx.taller.cuentas.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import mx.taller.cuentas.exception.CuentaBloqueadaException;
import mx.taller.cuentas.enums.EstatusCuenta;
import mx.taller.cuentas.exception.DatoInvalidoException;
import mx.taller.cuentas.exception.MontoInvalidoException;
import mx.taller.cuentas.exception.SaldoInsuficienteException; // Corregido: exception
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CuentaTest {
    private Cuenta cuenta;

    @BeforeEach
    public void preparar() {
        cuenta = new Cuenta("1000000000", "Rocio Juárez");
    }
//test 1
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
                () -> assertEquals(0, saldo.compareTo(BigDecimal.ZERO))
        );

    }
    //test 2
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

    //test 3
    @Test 
    @DisplayName("Ciclo 3: El saldo inical negativo lanza MontoInvalidoException")
    public void saldoInicialNegativo() {
        assertThrows(
                MontoInvalidoException.class,
                () -> new Cuenta("1000000000", "Rocio Juárez", new BigDecimal("-1"))
        );
        assertThrows(
                MontoInvalidoException.class,
                () -> new Cuenta("1000000000", "Rocio Juárez", null)
        );
    }

    //ciclo 4
    private void assertSaldo(String esperado, Cuenta cuenta) {
        assertEquals(0, cuenta.getSaldo().compareTo(new BigDecimal(esperado)));
    }
    @Test 
    @DisplayName("Ciclo 4: Abonar 50.00")
     public void abonar() {
        Cuenta cuentaConSaldo = new Cuenta("1000000000", "Rocio Juárez", new BigDecimal("100.00"));
        cuentaConSaldo.abonar(new BigDecimal("50.00"));
        assertSaldo("150.00", cuentaConSaldo);  
    }

    //test 5
    @Test 
    @DisplayName("Ciclo 5: Validación del monto a abonar")
   public void validarMontoAbonado() {
        assertThrows(MontoInvalidoException.class, () -> {
            cuenta.abonar(new BigDecimal("-1"));
        });
        assertThrows(MontoInvalidoException.class, () -> {
            cuenta.abonar(BigDecimal.ZERO);
        });
        assertThrows(MontoInvalidoException.class, () -> {
            cuenta.abonar(null);
        });

        assertSaldo("0", cuenta);
    }

    //test 6
    @Test 
    @DisplayName("Ciclo 6: Cargar 30 y dejarlo en 70")
    public void cargarMonto() {
        Cuenta cargarCuenta = new Cuenta("1000000000", "Rocio Juárez", new BigDecimal("100.00"));
        cargarCuenta.cargar(new BigDecimal("30.00"));
        assertSaldo("70.00", cargarCuenta);
    }

 //test 7
    @Test
    @DisplayName("Ciclo 7: Validación del monto en cargar")
    public void validarMontoCargar() {
        assertThrows(MontoInvalidoException.class, () -> {
            cuenta.cargar(new BigDecimal("-1"));
        });
        assertThrows(MontoInvalidoException.class, () -> {
            cuenta.cargar(BigDecimal.ZERO);
        });
        assertThrows(MontoInvalidoException.class, () -> {
            cuenta.cargar(null);
        });

        assertSaldo("0", cuenta);
    }
    
    //test 8
        @Test
    @DisplayName("Ciclo 8 R3: cargar más del saldo disponible lanza SaldoInsuficienteException y no cambia el saldo")
    public void cargarMasQueElSaldoEsInsuficiente() {
        assertThrows(SaldoInsuficienteException.class, () -> {
            cuenta.cargar(new BigDecimal("0.01"));
        });

        // Se verifica AFUERA que el saldo siguió intacto en 0
        assertEquals(0, BigDecimal.ZERO.compareTo(cuenta.getSaldo()));
    }
     
//test 9
    @Test
    @DisplayName("Ciclo 9: Toda cuenta nueva nace ACTIVA")
    public void cuentaNuevaNaceActiva() {
        assertEquals(EstatusCuenta.ACTIVA, cuenta.getEstatus());

        Cuenta cuentaConSaldo = new Cuenta("1000000000", "Rocio Juárez", new BigDecimal("100.00"));
        assertEquals(EstatusCuenta.ACTIVA, cuentaConSaldo.getEstatus());
    }
//test 10
    @Test
    @DisplayName("Ciclo 10: Cuenta BLOQUEADA")
    public void bloquearCuenta() {
        cuenta.bloquear();
        assertEquals(EstatusCuenta.BLOQUEADA, cuenta.getEstatus());
    }
    
//test 11
    @Test
    @DisplayName("Ciclo 11: desbloquear la cuenta")
    public void desbloquearCuenta() {
        cuenta.bloquear();
        cuenta.desbloquear();
        assertEquals(EstatusCuenta.ACTIVA, cuenta.getEstatus());
    }

    //test 12
    @Test
    @DisplayName("Ciclo 12: Una cuenta bloqueada no acepta abonos y el saldo no cambia")
    public void cuentaBloqueadaNoAceptaAbonos() {
        cuenta.bloquear();
        assertThrows(CuentaBloqueadaException.class, () -> {
            cuenta.abonar(new BigDecimal("100.00"));
        });
        assertSaldo("0", cuenta);
    }

    //test 13
    @Test
    @DisplayName("Ciclo 13: Una cuenta bloqueada no acepta cargos y el saldo no cambia")
    public void cuentaBloqueadaNoAceptaCargos() {
        cuenta.abonar(new BigDecimal("200.00"));
        cuenta.bloquear();
        assertThrows(CuentaBloqueadaException.class, () -> {
            cuenta.cargar(new BigDecimal("50.00"));
        });
        assertSaldo("200.00", cuenta);
    }
    // Ciclo 14
    @Test
    @DisplayName("Ciclo 14: actualizarTitular cambia el titular de la cuenta")
    void actualizarTitularCambiaElTitular() {
        Cuenta cuenta = new Cuenta("1000000000", "Ana López");
        cuenta.actualizarTitular("Ana María López");
        assertEquals("Ana María López", cuenta.getNombre());
    }
  // Ciclo 15
    @Test
    @DisplayName("Ciclo 15: actualizarTitular con titular vacío o nulo lanza DatoInvalidoException y no cambia")
    void actualizarTitularVacioONuloLanzaExcepcion() {
        Cuenta cuenta = new Cuenta("1000000000", "Ana López");

    assertAll(
        () -> assertThrows(DatoInvalidoException.class, () -> cuenta.actualizarTitular("")),
        () -> assertThrows(DatoInvalidoException.class, () -> cuenta.actualizarTitular(null)),
        () -> assertEquals("Ana López", cuenta.getNombre())
    );
    
    }
}