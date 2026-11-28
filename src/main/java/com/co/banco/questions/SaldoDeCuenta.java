package com.co.banco.questions;

import com.co.banco.userinterfaces.AccountsOverviewPage;
import com.co.banco.utils.ConversorMoneda;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

import java.math.BigDecimal;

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
        String texto = Text.of(AccountsOverviewPage.SALDO_DE_CUENTA.of(numeroCuenta))
                .answeredBy(actor);

        return ConversorMoneda.convertir(texto);
    }
}