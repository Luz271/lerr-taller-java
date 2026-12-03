package mx.taller.cuentas.config;

//Está importación permite ejecutar código al iniciar la aplicación Spring Boot mediante CommandLineRunner
import org.springframework.boot.CommandLineRunner;
//Esta importación nos ayuda con el @Component
import org.springframework.stereotype.Component;
//Esta importación nos ayuda con el @Slf4j, recordemos que nos permite usar el log para registrar información
import lombok.extern.slf4j.Slf4j;
//Importamos la interfaz del servicio de número de cuenta
import mx.taller.cuentas.service.NumeroCuentaService;

@Component // Esta anotación nos ayuda a realizar inyección de dependencias y a que Spring gestione este componente automáticamente
@Slf4j/*Esta anotación nos permite usar el log para imprimir información en la consola, podemos utilizarlo no solo
log.info(), si no también log.debug(), log.error()*/

public class InicioRunner implements CommandLineRunner { // -> ESTA CLASE SE DEFINE UNA TAREA QUE SE EJECUTA AL INICIAR LA APLICACIÓN
    private final NumeroCuentaService numeroCuentaService; //Aquí creamos el atributo para inyectar el servicio de número de cuenta

    public InicioRunner(NumeroCuentaService numeroCuentaService) { //inicializacion del constructor
        this.numeroCuentaService = numeroCuentaService; //zona de inyección del servicio de numero de cuenta
    }

    @Override // -> Nos ayuda a sobreescribir un metodo antes definido previamente en una clase padre/interfaz
    public void run(String... args) throws Exception {
        /*Este log.info nos ayuda para registrar un mensaje en la consola o bien en un registro de logs.*/
        log.debug("cuentas inicializadas"); //log que ayuda a informar que las cuentas han sido inicializadas
        //agregamos un segundo log info para que nos muestre el mensaje en consola
        log.debug("Número de cuenta siguiente: " + numeroCuentaService.siguiente()); //log que muestra el siguiente número de cuenta
    }
}