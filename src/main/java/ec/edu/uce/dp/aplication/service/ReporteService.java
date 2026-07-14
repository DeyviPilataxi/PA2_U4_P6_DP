package ec.edu.uce.dp.aplication.service;

import java.util.List;

import ec.edu.uce.dp.aplication.interceptors.MedirTiempo;
import ec.edu.uce.dp.domain.model.Reporte;
import ec.edu.uce.dp.infraestructure.repository.ReporteRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ReporteService {

    @Inject
    private ReporteRepositoryImpl reporteRepositoryImpl;

    public List<Reporte> buscarTodos() {
        return (List<Reporte>) this.reporteRepositoryImpl.findAll();

    }

    public Reporte buscarPorId(Integer id) {

        return this.reporteRepositoryImpl.findById(id);

    }

    public void guardar(Reporte reporte) {

        this.reporteRepositoryImpl.persist(reporte);
    }

    public void eliminar(Integer id) {
        this.reporteRepositoryImpl.delete(this.buscarPorId(id));

    }

    public void actualizar(Reporte reporteActualizado, Integer id) {
        Reporte reporteBase = this.buscarPorId(id);
        reporteBase.setStatus(reporteActualizado.getStatus());
        reporteBase.setNombre(reporteActualizado.getNombre());
        reporteBase.setFecha(reporteActualizado.getFecha());
        reporteBase.setReportType(reporteActualizado.getReportType());

        // no hace falta realizar explicitamente un update

    }

    public void actualizar2(Reporte reporte) {
        Reporte reporteBase = this.buscarPorId(reporte.getId());
    }

}
