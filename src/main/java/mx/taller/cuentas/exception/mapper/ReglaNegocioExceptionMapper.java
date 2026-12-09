package mx.taller.cuentas.exception.mapper;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import mx.taller.cuentas.dto.ErrorDto;
import mx.taller.cuentas.exception.DatoInvalidoException;
import mx.taller.cuentas.exception.ReglaNegocioException;

/** Un dato inválido es 400; cualquier otra regla de negocio violada es 409. */
@Provider
public class ReglaNegocioExceptionMapper implements ExceptionMapper<ReglaNegocioException> {

    @Override
    public Response toResponse(ReglaNegocioException exception) {
        if(exception instanceof DatoInvalidoException){
            ErrorDto errorDto = new ErrorDto("DATO_INVALIDO",
                exception.getMessage());

            return Response.status(Response.Status.BAD_REQUEST).entity(errorDto).build();
            }else{
                ErrorDto errorDto = new ErrorDto(ErrorDto.codigoDe(exception), exception.getMessage());
                return Response.status(Response.Status.CONFLICT).entity(errorDto).build();
            }
        }
        
    }
