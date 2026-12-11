package mx.taller.cuentas.resource;

import java.net.URI;
import java.util.List;

import org.springframework.stereotype.Component;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import mx.taller.cuentas.dto.SucursalRequestDto;
import mx.taller.cuentas.model.Sucursal;
import mx.taller.cuentas.service.SucursalService;

@Component
@Path("/sucursales")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SucursalResource {

    private final SucursalService sucursalService;

    public SucursalResource(SucursalService sucursalService) {
        this.sucursalService = sucursalService;
    }

    @GET
    public List<Sucursal> listar() {
        return sucursalService.listar();
    }

    @GET
    @Path("/{id}")
    public Sucursal buscarPorId(@PathParam("id") Long id) {
        return sucursalService.buscarPorId(id);
    }

    @POST
    public Response crear(SucursalRequestDto dto) {
        Sucursal sucursal = sucursalService.crear(dto.getClave(), dto.getNombre(), dto.getCiudad());
        return Response.created(URI.create("/sucursales/" + sucursal.getId()))
                .entity(sucursal)
                .build();
    }

    @PUT
    @Path("/{id}")
    public Response actualizar(@PathParam("id") Long id, SucursalRequestDto dto) {
        return Response.ok(sucursalService.actualizar(id, dto.getNombre(), dto.getCiudad())).build();
    }

    @DELETE
    @Path("/{id}")
    public Response cerrar(@PathParam("id") Long id) {
        sucursalService.cerrar(id);
        return Response.noContent().build();
    }
}