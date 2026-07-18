package ec.edu.uce.dp.web.resource;

import ec.edu.uce.dp.aplication.service.TransferenciaService;
import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;

@Path("/transferencia")
public class RecursoTransferencia {

    @Inject
    private TransferenciaService transferenciaService;

    @Path("/realizar")
    // el post esta a nivel mas alto de todo ya que aqui esta haciedno insert
    @POST
    public String realizarTransferencia(TransferenciaResource transferenciaResource) {
        System.out.println("ID:" + Thread.currentThread().threadId());

        return this.transferenciaService.realizarTransferencia(transferenciaResource.getCuentaOrigen(),
                transferenciaResource.getCuentaDestino(), transferenciaResource.getMonto());

    }

    @Path("/realizarReactiva")
    // el post esta a nivel mas alto de todo ya que aqui esta haciedno insert
    @POST
    public String realizarTransferenciaReactiva(TransferenciaResource transferenciaResource) {
        System.out.println("ID:" + Thread.currentThread().threadId());

        return this.transferenciaService.realizarTransferenciaReactiva(transferenciaResource.getCuentaOrigen(),
                transferenciaResource.getCuentaDestino(), transferenciaResource.getMonto());

    }
}
