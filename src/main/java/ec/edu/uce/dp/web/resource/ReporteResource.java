package ec.edu.uce.dp.web.resource;

import ec.edu.uce.dp.aplication.service.ReporteService;
import ec.edu.uce.dp.domain.model.Reporte;
import jakarta.inject.Inject;
import jakarta.ws.rs.Path;

@Path("/reportes") // estoy diceindo acceder recurso de reportes
public class ReporteResource {

    @Inject
    private ReporteService reporteService;

    public Reporte buscarporId(Integer id) {
        return this.reporteService.buscarPorId(id);

    }

}
