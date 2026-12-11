package mx.taller.cuentas.dto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SucursalRequestDto {
    private String clave;
    private String nombre;
    private String ciudad;
}
