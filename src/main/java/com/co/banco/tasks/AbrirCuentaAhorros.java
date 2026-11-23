package com.co.banco.tasks;

import com.co.banco.questions.SaldoDeCuenta;
import com.co.banco.userinterfaces.AccountsOverviewPage;
import com.co.banco.userinterfaces.OpenAccountPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.math.BigDecimal;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.containsText;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AbrirCuentaAhorros implements Task {

    public static AbrirCuentaAhorros desdeCuentaInicial() {
        return Tasks.instrumented(AbrirCuentaAhorros.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        String cuentaInicial = actor.recall("CUENTA_INICIAL");

        // 1. Consultar y guardar saldo antes de abrir la cuenta
        actor.attemptsTo(Click.on(AccountsOverviewPage.LINK_ACCOUNTS_OVERVIEW));
        BigDecimal saldoInicialOrigen = SaldoDeCuenta.numero(cuentaInicial).answeredBy(actor);
        actor.remember("SALDO_INICIAL_CUENTA_1", saldoInicialOrigen);

        // 2. Abrir cuenta nueva de tipo SAVINGS
        actor.attemptsTo(
                Click.on(OpenAccountPage.LINK_OPEN_NEW_ACCOUNT),
                WaitUntil.the(OpenAccountPage.SELECT_TIPO_CUENTA, isVisible()).forNoMoreThan(10).seconds(),
                SelectFromOptions.byVisibleText("SAVINGS").from(OpenAccountPage.SELECT_TIPO_CUENTA),
                WaitUntil.the(OpenAccountPage.SELECT_CUENTA_ORIGEN, containsText(cuentaInicial)).forNoMoreThan(10).seconds(),
                SelectFromOptions.byVisibleText(cuentaInicial).from(OpenAccountPage.SELECT_CUENTA_ORIGEN),
                Click.on(OpenAccountPage.BTN_OPEN_NEW_ACCOUNT),
                WaitUntil.the(OpenAccountPage.NUEVO_NUMERO_CUENTA, isVisible()).forNoMoreThan(10).seconds()
        );

        // 3. Guardar número de cuenta nueva y su depósito inicial
        String nuevaCuenta = Text.of(OpenAccountPage.NUEVO_NUMERO_CUENTA).answeredBy(actor).trim();
        actor.remember("CUENTA_AHORROS", nuevaCuenta);

        actor.attemptsTo(Click.on(AccountsOverviewPage.LINK_ACCOUNTS_OVERVIEW));
        BigDecimal depositoInicial = SaldoDeCuenta.numero(nuevaCuenta).answeredBy(actor);
        actor.remember("DEPOSITO_APERTURA", depositoInicial);
    }
}