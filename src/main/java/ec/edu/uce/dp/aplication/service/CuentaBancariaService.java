package ec.edu.uce.dp.aplication.service;

import java.math.BigDecimal;

import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class CuentaBancariaService {

    public BigDecimal agregaMonto(String numeroCuenta, BigDecimal monto) {
        System.out.println("ID:" + Thread.currentThread().threadId());

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        BigDecimal saldo = BigDecimal.valueOf(100);
        saldo = saldo.add(monto);
        return saldo;
    }

    public BigDecimal restarMonto(String numeroCuenta, BigDecimal monto) {

        try {
            Thread.sleep(2000);
        } catch (Exception e) {
            e.printStackTrace();
        }
        BigDecimal saldo = BigDecimal.valueOf(2000);
        saldo = saldo.subtract(monto);
        return saldo;
    }

    public Uni<BigDecimal> agregaMontoPromesa(String numeroCuenta, BigDecimal monto) {// la promesa le digo que es
                                                                                      // bigdecimal

        return Uni.createFrom().item(this.agregaMonto(numeroCuenta, monto));
    }

    public Uni<BigDecimal> restarMontoPromesa(String numeroCuenta, BigDecimal monto) {

        return Uni.createFrom().item(() -> {

            // todo lo que demora en ejecucion
            return this.restarMonto(numeroCuenta, monto);
        });

    }
}
