package ec.edu.uce.dp.aplication.service;

import java.time.LocalDate;
import java.util.List;

import ec.edu.uce.dp.domain.model.Pago;
import ec.edu.uce.dp.domain.model.Reporte;
import ec.edu.uce.dp.infraestructure.repository.PagoRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PagoService {

    @Inject
    PagoRepositoryImpl pagoRepositoryImpl;

    public List<Pago> buscarTodos() {
        return this.pagoRepositoryImpl.findAll().list();

    }

    public Pago buscarPorId(Integer id) {

        return this.pagoRepositoryImpl.findById(id);

    }

    public void guardar(Pago pago) {

        this.pagoRepositoryImpl.persist(pago);
    }

    public void eliminar(Integer id) {
        this.pagoRepositoryImpl.delete(this.buscarPorId(id));

    }

    public void actualizar(Pago pagoActualizado, Integer id) {
        Pago pagoBase = this.buscarPorId(id);
        pagoBase.setPedidoId(pagoActualizado.getPedidoId());
        pagoBase.setTotal(pagoActualizado.getTotal());
        pagoBase.setEstado(pagoActualizado.getEstado());
        pagoBase.setFecha(pagoActualizado.getFecha());
        pagoBase.setMetodo(pagoActualizado.getMetodo());

    }

    public void actualizar2(Pago pago) {
        Pago pagoBase = this.buscarPorId(pago.getId());
    }

}