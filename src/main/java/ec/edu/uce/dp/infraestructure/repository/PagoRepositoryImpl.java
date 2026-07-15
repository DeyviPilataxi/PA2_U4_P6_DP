package ec.edu.uce.dp.infraestructure.repository;

import ec.edu.uce.dp.domain.model.Pago;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PagoRepositoryImpl
                implements PanacheRepositoryBase<Pago, Integer> {

}
