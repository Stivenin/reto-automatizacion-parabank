package com.co.banco.tasks;

import com.co.banco.userinterfaces.AccountsOverviewPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ConsultarCuentas implements Task {

    private final String numeroCuenta;

    public ConsultarCuentas(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public static ConsultarCuentas hastaVer(String numeroCuenta) {
        return Tasks.instrumented(ConsultarCuentas.class, numeroCuenta);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(AccountsOverviewPage.LINK_ACCOUNTS_OVERVIEW),
                WaitUntil.the(AccountsOverviewPage.SALDO_DE_CUENTA.of(numeroCuenta), isVisible())
                        .forNoMoreThan(10).seconds()
        );
    }
}