package ec.edu.uce.dp.web.resource;

import java.util.List;

import ec.edu.uce.dp.aplication.service.ReporteService;
import ec.edu.uce.dp.domain.model.Reporte;
import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("/reportes") // estoy diceindo acceder recurso de reportes
public class ReporteResource {

    @Inject
    private ReporteService reporteService;

    // http://localhost:8080/reportes/porId/1 el 1 significa que id quieres buscar
    @Path("/porId/{id1}") // estoy dicendo acceder recurso de reportes y el parametro que puse en
                          // pathparam es id
    @GET
    public Reporte buscarporId(@PathParam("id1") Integer id) {
        return this.reporteService.buscarPorId(id);

    }

    // http://localhost:8080/reportes/todos
    @Path("/todos")
    @GET // cuando solo quiero ver
    public List<Reporte> buscarTodos() {
        return this.reporteService.buscarTodos();

    }

    @Path("/guardar")
    @POST // PARA INSERTAR O CREAR
    public void guardar(Reporte reporte) {
        this.reporteService.guardar(reporte);
    }

    @Path("/actualizar/{id}")
    @PUT
    public void actualizar(Reporte reporte, @PathParam("id") Integer id) {
        this.reporteService.actualizar(reporte, id);

    }

    @Path("/eliminar/{id}")
    @DELETE
    public void eliminar(@PathParam("id") Integer id) {

    }

}
