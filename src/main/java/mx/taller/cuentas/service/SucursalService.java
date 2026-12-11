package mx.taller.cuentas.service;
import java.util.List;
import mx.taller.cuentas.model.Sucursal;

public interface SucursalService {
    List<Sucursal> listar();

    Sucursal buscarPorId(Long id);

    Sucursal crear(String clave, String nombre, String ciudad);

    Sucursal actualizar(Long id, String nombre, String ciudad);

    void cerrar(Long id);
}
