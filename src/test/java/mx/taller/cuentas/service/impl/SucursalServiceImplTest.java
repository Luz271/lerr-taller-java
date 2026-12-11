package mx.taller.cuentas.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.Optional;
import mx.taller.cuentas.exception.ClaveDuplicadaException;
import mx.taller.cuentas.exception.SucursalNoEncontradaException;
import mx.taller.cuentas.model.Sucursal;
import mx.taller.cuentas.repository.SucursalRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class SucursalServiceImplTest {

    @Mock
    private SucursalRepository sucursalRepository;

    @InjectMocks
    private SucursalServiceImpl sucursalService;

    @Test
    void crearCorrecto() {
        when(sucursalRepository.findByClave("SUC-001")).thenReturn(Optional.empty());
        when(sucursalRepository.save(any(Sucursal.class))).thenAnswer(inv -> {
            Sucursal s = inv.getArgument(0);
            s.setId(1L);
            return s;
        });

        Sucursal creada = sucursalService.crear("SUC-001", "Centro", "CDMX");

        assertNotNull(creada);
        assertEquals(1L, creada.getId());
        assertEquals("SUC-001", creada.getClave());
        assertEquals("Centro", creada.getNombre());
        assertEquals("CDMX", creada.getCiudad());
        verify(sucursalRepository).save(any(Sucursal.class));
    }

    @Test
    void crearConClaveRepetidaLanzaExcepcion() {
        Sucursal existente = new Sucursal("SUC-001", "Centro", "CDMX");
        when(sucursalRepository.findByClave("SUC-001")).thenReturn(Optional.of(existente));

        assertThrows(ClaveDuplicadaException.class, () ->
            sucursalService.crear("SUC-001", "Norte", "Monterrey")
        );

        verify(sucursalRepository, never()).save(any());
    }

    @Test
    void buscarPorIdCorrecto() {
        Sucursal sucursal = new Sucursal("SUC-001", "Centro", "CDMX");
        sucursal.setId(1L);
        when(sucursalRepository.findById(1L)).thenReturn(Optional.of(sucursal));

        Sucursal encontrada = sucursalService.buscarPorId(1L);

        assertNotNull(encontrada);
        assertEquals(1L, encontrada.getId());
        assertEquals("SUC-001", encontrada.getClave());
    }

    @Test
    void buscarPorIdNoEncontradoLanzaExcepcion() {
        when(sucursalRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(SucursalNoEncontradaException.class, () ->
            sucursalService.buscarPorId(99L)
        );
    }
}