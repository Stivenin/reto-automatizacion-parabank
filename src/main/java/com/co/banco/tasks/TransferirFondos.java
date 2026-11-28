package com.co.banco.tasks;

import com.co.banco.questions.SaldoDeCuenta;
import com.co.banco.userinterfaces.TransferFundsPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.math.BigDecimal;
import java.util.Objects;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.containsText;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class TransferirFondos implements Task {

    private final BigDecimal monto;

    public TransferirFondos(BigDecimal monto) {
        this.monto = monto;
    }

    public static TransferirFondos porValor(BigDecimal monto) {
        return Tasks.instrumented(TransferirFondos.class, monto);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        String cuentaOrigen = Objects.requireNonNull(
                actor.recall("CUENTA_INICIAL"), "No se ha guardado la cuenta inicial");
        String cuentaDestino = Objects.requireNonNull(
                actor.recall("CUENTA_AHORROS"), "No se ha guardado la cuenta de ahorros");

        actor.attemptsTo(ConsultarCuentas.hastaVer(cuentaDestino));

        actor.remember("SALDO_ORIGEN_ANTES",
                SaldoDeCuenta.numero(cuentaOrigen).answeredBy(actor));
        actor.remember("SALDO_DESTINO_ANTES",
                SaldoDeCuenta.numero(cuentaDestino).answeredBy(actor));
        actor.remember("MONTO_TRANSFERENCIA", monto);

        actor.attemptsTo(
                Click.on(TransferFundsPage.LINK_TRANSFER_FUNDS),

                WaitUntil.the(TransferFundsPage.SELECT_FROM_ACCOUNT, containsText(cuentaOrigen))
                        .forNoMoreThan(10).seconds(),
                WaitUntil.the(TransferFundsPage.SELECT_TO_ACCOUNT, containsText(cuentaDestino))
                        .forNoMoreThan(10).seconds(),

                Enter.theValue(monto.toPlainString()).into(TransferFundsPage.INPUT_AMOUNT),
                SelectFromOptions.byVisibleText(cuentaOrigen)
                        .from(TransferFundsPage.SELECT_FROM_ACCOUNT),
                SelectFromOptions.byVisibleText(cuentaDestino)
                        .from(TransferFundsPage.SELECT_TO_ACCOUNT),
                Click.on(TransferFundsPage.BTN_TRANSFER),

                WaitUntil.the(TransferFundsPage.MSG_TRANSFER_SUCCESS, isVisible())
                        .forNoMoreThan(10).seconds()
        );
    }
}