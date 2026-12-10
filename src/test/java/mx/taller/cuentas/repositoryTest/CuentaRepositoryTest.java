package mx.taller.cuentas.repositoryTest;

import java.math.BigDecimal;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import mx.taller.cuentas.model.Cuenta;
import mx.taller.cuentas.enums.EstatusCuenta;
import mx.taller.cuentas.repository.CuentaRepository;

@DataJpaTest
public class CuentaRepositoryTest {

    private final CuentaRepository cuentaRepository;
    private final TestEntityManager testEntityManager;

    @Autowired
    public CuentaRepositoryTest(CuentaRepository cuentaRepository, TestEntityManager testEntityManager) {
        this.cuentaRepository = cuentaRepository;
        this.testEntityManager = testEntityManager;
    }

    @Test
    @DisplayName("1. Guardar una cuenta en el repositorio")
    public void guardarCuenta() {
        Cuenta cuenta = new Cuenta("1000000000", "Rocio Juárez", new BigDecimal("100.00"));
        Cuenta guardada = cuentaRepository.save(cuenta);

        assertNotNull(guardada.getId());
    }

    @Test
    @DisplayName("2. Buscar cuenta por id después de flush y clear")
    public void buscarPorId() {
        Cuenta cuenta = new Cuenta("1000000001", "Carlos Pérez", new BigDecimal("250.50"));
        Cuenta guardada = cuentaRepository.save(cuenta);

        testEntityManager.flush();
        testEntityManager.clear();

        Optional<Cuenta> encontrada = cuentaRepository.findById(guardada.getId());

        assertTrue(encontrada.isPresent());
        assertEquals("1000000001", encontrada.get().getNumero());
        assertEquals("Carlos Pérez", encontrada.get().getNombre());
        assertEquals(0, new BigDecimal("250.50").compareTo(encontrada.get().getSaldo()));
        assertEquals(EstatusCuenta.ACTIVA, encontrada.get().getEstatus());
    }

    @Test
    @DisplayName("3. Buscar por campo derivado findByNumero")
    public void buscarPorNumero() {
        Cuenta cuenta = new Cuenta("1000000002", "Laura Gómez", new BigDecimal("500.00"));
        cuentaRepository.save(cuenta);

        testEntityManager.flush();
        testEntityManager.clear();

        Optional<Cuenta> existente = cuentaRepository.findByNumero("1000000002");
        Optional<Cuenta> inexistente = cuentaRepository.findByNumero("9999999999");

        assertTrue(existente.isPresent());
        assertEquals("Laura Gómez", existente.get().getNombre());
        assertTrue(inexistente.isEmpty());
    }

    @Test
    @DisplayName("4. Eliminar cuenta por id")
    public void eliminarPorId() {
        Cuenta cuenta = new Cuenta("1000000003", "Mario Ruiz", new BigDecimal("150.00"));
        Cuenta guardada = cuentaRepository.save(cuenta);

        cuentaRepository.deleteById(guardada.getId());
        testEntityManager.flush();
        testEntityManager.clear();

        Optional<Cuenta> eliminada = cuentaRepository.findById(guardada.getId());

        assertTrue(eliminada.isEmpty());
    }
}