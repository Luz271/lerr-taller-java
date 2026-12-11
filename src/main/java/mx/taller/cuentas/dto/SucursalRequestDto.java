package mx.taller.cuentas.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class SucursalRequestDto {
    private String clave;
    private String nombre;
    private String ciudad;
}