package mx.taller.ResourceTest;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import jakarta.ws.rs.core.Response;
import java.util.List;
import mx.taller.cuentas.dto.SucursalRequestDto;
import mx.taller.cuentas.exception.ClaveDuplicadaException;
import mx.taller.cuentas.exception.SucursalNoEncontradaException;
import mx.taller.cuentas.model.Sucursal;
import mx.taller.cuentas.resource.SucursalResource;
import mx.taller.cuentas.service.SucursalService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class SucursalResourceTest {

    @Mock
    private SucursalService sucursalService;

    @InjectMocks
    private SucursalResource sucursalResource;

    @Test
    void crearDevuelve201() {
        Sucursal creada = new Sucursal("SUC-001", "Centro", "CDMX");
        creada.setId(1L);
        when(sucursalService.crear("SUC-001", "Centro", "CDMX")).thenReturn(creada);

        SucursalRequestDto dto = new SucursalRequestDto();
        dto.setClave("SUC-001");
        dto.setNombre("Centro");
        dto.setCiudad("CDMX");

        Response response = sucursalResource.crear(dto);

        assertEquals(201, response.getStatus());
        assertEquals("/sucursales/1", response.getLocation().toString());
        assertEquals(creada, response.getEntity());
    }

    @Test
    void crearClaveDuplicadaLanzaExcepcion() {
        when(sucursalService.crear("SUC-001", "Norte", "Monterrey"))
                .thenThrow(new ClaveDuplicadaException("Ya existe una sucursal con la clave: SUC-001"));

        SucursalRequestDto dto = new SucursalRequestDto();
        dto.setClave("SUC-001");
        dto.setNombre("Norte");
        dto.setCiudad("Monterrey");

        assertThrows(ClaveDuplicadaException.class, () -> sucursalResource.crear(dto));
    }

    @Test
    void buscarPorIdInexistenteLanzaExcepcion() {
        when(sucursalService.buscarPorId(99L))
                .thenThrow(new SucursalNoEncontradaException("Sucursal no encontrada: 99"));

        assertThrows(SucursalNoEncontradaException.class, () -> sucursalResource.buscarPorId(99L));
    }

    @Test
    void listarYcerrarCorrectos() {
        when(sucursalService.listar()).thenReturn(List.of(new Sucursal("SUC-001", "Centro", "CDMX")));
        assertEquals(1, sucursalResource.listar().size());

        Response deleteResponse = sucursalResource.cerrar(1L);
        assertEquals(204, deleteResponse.getStatus());
        verify(sucursalService).cerrar(1L);
    }
}