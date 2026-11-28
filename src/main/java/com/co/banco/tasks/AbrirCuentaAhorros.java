package com.co.banco.tasks;

import com.co.banco.questions.SaldoDeCuenta;
import com.co.banco.userinterfaces.OpenAccountPage;
import com.co.banco.utils.ConversorMoneda;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.util.Objects;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.containsText;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AbrirCuentaAhorros implements Task {

    public static AbrirCuentaAhorros desdeCuentaInicial() {
        return Tasks.instrumented(AbrirCuentaAhorros.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        String cuentaInicial = Objects.requireNonNull(
                actor.recall("CUENTA_INICIAL"), "No se ha guardado la cuenta inicial");

        // 1. Guardar el saldo de la cuenta origen antes de la apertura
        actor.attemptsTo(ConsultarCuentas.hastaVer(cuentaInicial));
        actor.remember("SALDO_INICIAL_CUENTA_1",
                SaldoDeCuenta.numero(cuentaInicial).answeredBy(actor));

        // 2. Diligenciar el formulario
        actor.attemptsTo(
                Click.on(OpenAccountPage.LINK_OPEN_NEW_ACCOUNT),
                WaitUntil.the(OpenAccountPage.SELECT_CUENTA_ORIGEN, containsText(cuentaInicial))
                        .forNoMoreThan(10).seconds(),
                SelectFromOptions.byVisibleText("SAVINGS")
                        .from(OpenAccountPage.SELECT_TIPO_CUENTA),
                SelectFromOptions.byVisibleText(cuentaInicial)
                        .from(OpenAccountPage.SELECT_CUENTA_ORIGEN),
                WaitUntil.the(OpenAccountPage.TEXTO_DEPOSITO_MINIMO, containsText("$"))
                        .forNoMoreThan(10).seconds()
        );

        // 3. Guardar el depósito inicial que exige el portal
        String aviso = Text.of(OpenAccountPage.TEXTO_DEPOSITO_MINIMO).answeredBy(actor);
        String valor = aviso.replaceAll("(?s).*minimum of(.*?)must be deposited.*", "$1");
        actor.remember("DEPOSITO_APERTURA", ConversorMoneda.convertir(valor));

        // 4. Abrir la cuenta
        actor.attemptsTo(
                Click.on(OpenAccountPage.BTN_OPEN_NEW_ACCOUNT),
                WaitUntil.the(OpenAccountPage.NUEVO_NUMERO_CUENTA, isVisible())
                        .forNoMoreThan(10).seconds()
        );

        actor.remember("CUENTA_AHORROS",
                Text.of(OpenAccountPage.NUEVO_NUMERO_CUENTA).answeredBy(actor).trim());
    }
}