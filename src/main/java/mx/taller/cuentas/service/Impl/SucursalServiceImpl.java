package mx.taller.cuentas.service.impl;

import java.util.List;
import mx.taller.cuentas.exception.ClaveDuplicadaException;
import mx.taller.cuentas.model.Sucursal;
import mx.taller.cuentas.repository.SucursalRepository;
import mx.taller.cuentas.service.SucursalService;
import org.springframework.stereotype.Service;

@Service
public class SucursalServiceImpl implements SucursalService {

    private final SucursalRepository sucursalRepository;

    public SucursalServiceImpl(SucursalRepository sucursalRepository) {
        this.sucursalRepository = sucursalRepository;
    }

    @Override
    public List<Sucursal> listar() {
        return List.of();
    }

    @Override
    public Sucursal buscarPorId(Long id) {
        return sucursalRepository.findById(id).orElse(null);
    }

    @Override
    public Sucursal crear(String clave, String nombre, String ciudad) {
        if (sucursalRepository.findByClave(clave).isPresent()) {
            throw new ClaveDuplicadaException("Ya existe una sucursal con la clave: " + clave);
        }
        Sucursal nueva = new Sucursal(clave, nombre, ciudad);
        return sucursalRepository.save(nueva);
    }

    @Override
    public Sucursal actualizar(Long id, String nombre, String ciudad) {
        return null;
    }

    @Override
    public void cerrar(Long id) {
    }
}