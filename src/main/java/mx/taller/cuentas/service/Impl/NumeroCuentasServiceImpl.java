package mx.taller.cuentas.service.Impl;

import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Service;
import mx.taller.cuentas.service.NumeroCuentaService;


@Service 
public class NumeroCuentasServiceImpl implements NumeroCuentaService{


    private final AtomicLong contador=new AtomicLong(1_0000_000_000L);


    @Override 
    public String siguiente() {
        return Long.toString(contador.getAndIncrement());
    }
}