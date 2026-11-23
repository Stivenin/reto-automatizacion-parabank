package com.co.banco.questions;

import com.co.banco.userinterfaces.AccountsOverviewPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.math.BigDecimal;
import java.math.RoundingMode;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.containsText;

public class SaldoDeCuenta implements Question<BigDecimal> {

    private final String numeroCuenta;

    public SaldoDeCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public static SaldoDeCuenta numero(String numeroCuenta) {
        return new SaldoDeCuenta(numeroCuenta);
    }

    @Override
    public BigDecimal answeredBy(Actor actor) {
        actor.attemptsTo(
                WaitUntil.the(AccountsOverviewPage.SALDO_DE_CUENTA.of(numeroCuenta), containsText("$"))
                        .forNoMoreThan(15).seconds()
        );

        String saldoTexto = Text.of(AccountsOverviewPage.SALDO_DE_CUENTA.of(numeroCuenta)).answeredBy(actor);
        String limpio = saldoTexto.replace("$", "").replace(",", "").trim();

        return new BigDecimal(limpio).setScale(2, RoundingMode.HALF_UP);
    }
}