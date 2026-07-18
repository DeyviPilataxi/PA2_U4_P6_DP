package ec.edu.uce.dp.aplication.service;

import java.math.BigDecimal;

import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class TransferenciaService {

    @Inject
    private CuentaBancariaService cuentaBancariaService;

    @Inject
    private MailService mailService;

    @Inject
    private AuditoriaService auditoriaService;

    public String realizarTransferencia(String cuentaOrigen, String cuentaDestino, BigDecimal monto) {

        // imprimir el id del hilo
        System.out.println("ID:" + Thread.currentThread().threadId());

        long tiempoInicio = System.currentTimeMillis();

        BigDecimal saldoDestino = this.cuentaBancariaService.agregaMonto(cuentaOrigen, monto);
        BigDecimal saldoOrigen = this.cuentaBancariaService.restarMonto(cuentaDestino, monto);
        this.mailService.enviarMail("Deyvi@gmail.com", "asunto", "mensaje");
        this.auditoriaService.guardar("Auditoria");

        String mensaje = "Se realizo con exito, su saldo destino es " + saldoDestino + "su saldo origen es "
                + saldoOrigen;

        long tiempoFinal = System.currentTimeMillis();
        System.out.println("tiempo total : " + (tiempoFinal - tiempoInicio) + "ms");

        return mensaje;

    }

    public String realizarTransferenciaReactiva(String cuentaOrigen, String cuentaDestino, BigDecimal monto) {

        // imprimir el id del hilo
        System.out.println("ID:" + Thread.currentThread().threadId());

        long tiempoInicio = System.currentTimeMillis();

        Uni<BigDecimal> saldoDestino = this.cuentaBancariaService.agregaMontoPromesa(cuentaOrigen, monto);
        Uni<BigDecimal> saldoOrigen = this.cuentaBancariaService.restarMontoPromesa(cuentaDestino, monto);

        this.mailService.enviarMail("Deyvi@gmail.com", "asunto", "mensaje");
        this.auditoriaService.guardar("Auditoria");

        Uni.combine().all().unis(saldoDestino, saldoOrigen).asTuple().map(resultado -> {
            String mensaje = "Se realizo con exito, su saldo destino es " + resultado.getItem1() + "su saldo origen es "
                    + resultado.getItem2();
            System.out.println(mensaje);
            return mensaje;
        }).toString();

        long tiempoFinal = System.currentTimeMillis();
        System.out.println("tiempo total : " + (tiempoFinal - tiempoInicio) + "ms");

        return "finalizado";

    }

}
