package ec.edu.uce.dp.web.resource;

import java.util.List;

import ec.edu.uce.dp.aplication.service.PagoService;
import ec.edu.uce.dp.domain.model.Pago;
import ec.edu.uce.dp.domain.model.Reporte;
import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("/pagos")
public class PagoResource {

    @Inject
    private PagoService pagoService;

    @Path("/porId/{id}")
    @GET
    public Pago buscarporId(Integer id) {
        return this.pagoService.buscarPorId(id);

    }

    @Path("/todos")
    @GET
    public List<Pago> buscarTodos() {
        return this.pagoService.buscarTodos();
    }

    @Path("/guardar")
    @POST
    public void guardar(Pago pago) {
        this.pagoService.guardar(pago);
    }

    @Path("/actualizar/{id}")
    @PUT
    public void actualizar(Pago pago, @PathParam("id") Integer id) {
        this.pagoService.actualizar(pago, id);
    }

    @Path("/eliminar/{id}")
    @DELETE
    public void eliminar(@PathParam("id") Integer id) {
        this.pagoService.eliminar(id);
    }

}
