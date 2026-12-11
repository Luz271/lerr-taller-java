package mx.taller.ResourceTest;

import java.math.BigDecimal;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import jakarta.ws.rs.core.Response;
import mx.taller.cuentas.dto.CuentaRequestDto;
import mx.taller.cuentas.exception.CuentaNoEncontradaException;
import mx.taller.cuentas.model.Cuenta;
import mx.taller.cuentas.resource.CuentaResource;
import mx.taller.cuentas.service.CuentaService;

@ExtendWith(MockitoExtension.class)
public class CuentaResourceTest {

    @Mock
    private CuentaService cuentaService;

    @InjectMocks
    private CuentaResource cuentaResource;

    @Test
    @DisplayName("consultar responde con la cuenta que devuelve el servicio")
    public void consultar200CuentaExiste() {
        Cuenta cuenta = new Cuenta("1000000001", "Luz elena", new BigDecimal("500.00"));
        cuenta.setId(4L);
        when(cuentaService.consultar(4L)).thenReturn(cuenta);

        // ACT
        Cuenta resultado = cuentaResource.consultar(4L);

        // ASSERT
        assertEquals(cuenta, resultado);
        verify(cuentaService).consultar(4L);
    }

    @Test
    @DisplayName("consultar cuenta inexistente deja pasar la excepción")
    public void consultarInaxistenteConExcepcion() {
        when(cuentaService.consultar(1001L)).thenThrow(CuentaNoEncontradaException.class);

        // ASSERT
        assertThrows(CuentaNoEncontradaException.class, () -> {
            // ACT
            cuentaResource.consultar(1001L);
        });
    }

    @Test
    @DisplayName("Abrir una cuenta regresa 201 y la locación es /cuentas/1")
    public void abrirCuentaCon201() {
        // ARRANGE
        CuentaRequestDto dto = new CuentaRequestDto();
        dto.setTitular("Ramiro Juárez");
        dto.setSaldoInicial(BigDecimal.TEN);

        Cuenta cuenta = new Cuenta("1000000002", "Ramiro Juárez", BigDecimal.TEN);
        cuenta.setId(1L);
        when(cuentaService.abrir("Ramiro Juárez", BigDecimal.TEN)).thenReturn(cuenta);

        // ACT
        Response response = cuentaResource.abrir(dto);

        // ASSERT
        assertEquals(201, response.getStatus());
        assertEquals("/cuentas/1", response.getLocation().toString());
        verify(cuentaService).abrir(anyString(), any());
    }

    @Test
    @DisplayName("Cerrar una cuenta verificada sin saldo")
    public void cerrarCuentaSinSaldo() {
        // ARRANGE
        doNothing().when(cuentaService).cerrar(3L);

        // ACT
        Response response = cuentaResource.cerrar(3L);

        // ASSERT
        assertEquals(204, response.getStatus());
        verify(cuentaService).cerrar(3L);
    }
}