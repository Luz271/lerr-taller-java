package mx.taller.cuentas.service.impl;

import java.util.List;
import mx.taller.cuentas.exception.ClaveDuplicadaException;
import mx.taller.cuentas.exception.SucursalNoEncontradaException;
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
        return sucursalRepository.findAll();
    }

    @Override
    public Sucursal buscarPorId(Long id) {
        return sucursalRepository.findById(id)
                .orElseThrow(() -> new SucursalNoEncontradaException("Sucursal no encontrada: " + id));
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
        Sucursal existente = buscarPorId(id);
        existente.setNombre(nombre);
        existente.setCiudad(ciudad);
        return sucursalRepository.save(existente);
    }

    @Override
    public void cerrar(Long id) {
        Sucursal existente = buscarPorId(id);
        sucursalRepository.delete(existente);
    }
}