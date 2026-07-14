package ec.edu.uce.dp.infraestructure.repository;

import ec.edu.uce.dp.domain.model.Reporte;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ReporteRepositoryImpl implements PanacheRepositoryBase<Reporte, Integer> {

    public Reporte buscarPorNumero(String nombre) {
        return null;
    }

}
