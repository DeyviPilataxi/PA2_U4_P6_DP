package ec.edu.uce.dp.web.resource;

import ec.edu.uce.dp.aplication.service.PagoService;
import ec.edu.uce.dp.domain.model.Pago;
import ec.edu.uce.dp.domain.model.Reporte;
import jakarta.inject.Inject;
import jakarta.ws.rs.Path;

@Path("/pagos")
public class PagoResource {

    @Inject
    private PagoService pagoService;

    public Pago buscarporId(Integer id) {
        return this.pagoService.buscarPorId(id);

    }

}
