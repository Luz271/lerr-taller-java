package mx.taller.cuentas.service.impl;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.never;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.doThrow;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import mx.taller.cuentas.exception.CuentaConSaldoException;
import mx.taller.cuentas.exception.CuentaNoEncontradaException;
import mx.taller.cuentas.model.Cuenta;
import mx.taller.cuentas.repository.CuentaRepository;
import mx.taller.cuentas.service.NumeroCuentaService;

@ExtendWith(MockitoExtension.class)
class CuentaServiceImplTest {

    @Mock
    private CuentaRepository cuentaRepository;

    @Mock
    private NumeroCuentaService numeroCuentaService;

    @InjectMocks
    private CuentaServiceImpl cuentaService;

    // Paso 1 - M06
    @Test
    @DisplayName("P1: abrir solicita número, crea la cuenta y la guarda")
    void abrirCreaYGuardaCuenta() {
        when(numeroCuentaService.siguiente()).thenReturn("1000000000");
        when(cuentaRepository.save(any(Cuenta.class))).thenAnswer(invocacion -> {
            Cuenta c = invocacion.getArgument(0);
            c.setId(1L);
            return c;
        });

        Cuenta resultado = cuentaService.abrir("Ana López", new BigDecimal("100.00"));

        assertAll(
            () -> assertEquals(1L, resultado.getId()),
            () -> assertEquals("1000000000", resultado.getNumero()),
            () -> assertEquals("Ana López", resultado.getNombre())
        );
        verify(numeroCuentaService, times(1)).siguiente();
        verify(cuentaRepository).save(any(Cuenta.class));
    }

    // Paso 2 - M06
    @Test 
    @DisplayName("P2: devuelve la cuenta que da findById")
    public void consultar() {
        Cuenta cuenta = new Cuenta("1000000000", "Ana López", new BigDecimal("100.00"));
        cuenta.setId(1L);
        when(cuentaRepository.findById(1L)).thenReturn(Optional.of(cuenta));
        Cuenta resultado = cuentaService.consultar(1L);
        assertSame(cuenta, resultado);
    }

    // Paso 3 - M06
    @Test 
    @DisplayName("P3: consultar lanza CuentaNoEncontradaException si no existe")
    public void consultarCuentaNoEncontrada() {
        when(cuentaRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(CuentaNoEncontradaException.class, () -> cuentaService.consultar(99L));
    }

    // Paso 4 - M06
    @Test
    @DisplayName("P4: listar devuelve las cuentas del repositorio")
    public void listar() {
        Cuenta c1 = new Cuenta("1000000000", "Ana López", new BigDecimal("100.00"));
        c1.setId(1L);
        Cuenta c2 = new Cuenta("1000000001", "Luis Pérez", new BigDecimal("200.00"));
        c2.setId(2L);
        when(cuentaRepository.findAll()).thenReturn(List.of(c1, c2));

        List<Cuenta> resultado = cuentaService.listar();

        assertEquals(2, resultado.size());
    }

    // Paso 5 - M06
    @Test
    @DisplayName("P5: actualizarTitular de una cuenta inexistente lanza CuentaNoEncontradaException y no guarda")
    void actualizarTitularCuentaInexistente() {
    when(cuentaRepository.findById(99L)).thenReturn(Optional.empty());

    assertThrows(CuentaNoEncontradaException.class,
            () -> cuentaService.actualizarTitular(99L, "Ana María López"));

    verify(cuentaRepository, never()).save(any(Cuenta.class));
}

// Paso 6 - M06
@Test
@DisplayName("P6: actualizarTitular cambia el titular de la cuenta y la guarda")
void actualizarTitularCambiaYGuarda() {
    Cuenta cuenta = new Cuenta("1000000000", "Ana López", new BigDecimal("100.00"));
    cuenta.setId(1L);
    when(cuentaRepository.findById(1L)).thenReturn(Optional.of(cuenta));
    when(cuentaRepository.save(any(Cuenta.class))).thenAnswer(invocacion -> invocacion.getArgument(0));

    Cuenta resultado = cuentaService.actualizarTitular(1L, "Ana María López");

    assertEquals("Ana María López", resultado.getNombre());
    verify(cuentaRepository).save(cuenta);
    }

    // Paso 7 - M06
    @Test
    @DisplayName("P7: cerrar de una cuenta inexistente lanza CuentaNoEncontradaException y no borra")
    void cerrarCuentaInexistente() {
    when(cuentaRepository.findById(99L)).thenReturn(Optional.empty());

    assertThrows(CuentaNoEncontradaException.class, () -> cuentaService.cerrar(99L));

    verify(cuentaRepository, never()).deleteById(anyLong());
    }

    // Paso 8 - M06
    @Test
    @DisplayName("P8: cerrar de una cuenta con saldo 0.00 la borra")
    void cerrarCuentaConSaldoCeroLaBorra() {
    Cuenta cuenta = new Cuenta("1000000000", "Ana López", BigDecimal.ZERO);
    cuenta.setId(1L);
    when(cuentaRepository.findById(1L)).thenReturn(Optional.of(cuenta));
    cuentaService.cerrar(1L);
    verify(cuentaRepository).deleteById(1L);
    }

    // Paso 9 - M06
    @Test
    @DisplayName("P9: cerrar de una cuenta con saldo positivo lanza CuentaConSaldoException y no borra")
    void cerrarCuentaConSaldoLanzaExcepcion() {
    Cuenta cuenta = new Cuenta("1000000000", "Ana López", new BigDecimal("100.00"));
    cuenta.setId(1L);
    when(cuentaRepository.findById(1L)).thenReturn(Optional.of(cuenta));
    assertThrows(CuentaConSaldoException.class, () -> cuentaService.cerrar(1L));
    verify(cuentaRepository, never()).deleteById(anyLong());
    }

    // Paso 10 - M06
    @Test
    @DisplayName("P10: si el repositorio falla al borrar, la excepción llega a quien llamó")
    void cerrarPropagaFallaDelRepositorio() {
    Cuenta cuenta = new Cuenta("1000000000", "Ana López", BigDecimal.ZERO);
    cuenta.setId(1L);
    when(cuentaRepository.findById(1L)).thenReturn(Optional.of(cuenta));
    doThrow(new IllegalStateException("Error al borrar")).when(cuentaRepository).deleteById(1L);
    assertThrows(IllegalStateException.class, () -> cuentaService.cerrar(1L));
}

}