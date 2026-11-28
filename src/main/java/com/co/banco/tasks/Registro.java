package com.co.banco.tasks;

import com.co.banco.userinterfaces.AccountsOverviewPage;
import com.co.banco.userinterfaces.RegistroPage;
import com.co.banco.userinterfaces.RegistroUsuario;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class Registro implements Task {

    public static Registro enterCredentials() {
        return Tasks.instrumented(Registro.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        String unico = String.valueOf(System.currentTimeMillis());
        String usuario = "stiven" + unico;
        String contrasena = "Pwd" + unico.substring(unico.length() - 6);
        String ssn = unico.substring(unico.length() - 9);

        actor.attemptsTo(
                Click.on(RegistroPage.LINK_REGISTER),

                WaitUntil.the(RegistroUsuario.INPUT_FIRST_NAME, isVisible())
                        .forNoMoreThan(10).seconds(),

                Enter.theValue("Stiven").into(RegistroUsuario.INPUT_FIRST_NAME),
                Enter.theValue("Infante").into(RegistroUsuario.INPUT_LAST_NAME),
                Enter.theValue("Calle 15 # 8-40").into(RegistroUsuario.INPUT_ADDRESS),
                Enter.theValue("Bogota").into(RegistroUsuario.INPUT_CITY),
                Enter.theValue("Cundinamarca").into(RegistroUsuario.INPUT_STATE),
                Enter.theValue("110111").into(RegistroUsuario.INPUT_ZIP_CODE),
                Enter.theValue("3009876543").into(RegistroUsuario.INPUT_PHONE),
                Enter.theValue(ssn).into(RegistroUsuario.INPUT_SSN),
                Enter.theValue(usuario).into(RegistroUsuario.INPUT_USERNAME),
                Enter.theValue(contrasena).into(RegistroUsuario.INPUT_PASSWORD),
                Enter.theValue(contrasena).into(RegistroUsuario.INPUT_CONFIRM),

                Click.on(RegistroUsuario.BTN_REGISTER),

                WaitUntil.the(RegistroUsuario.MSG_REGISTRO_EXITOSO, isVisible())
                        .forNoMoreThan(10).seconds(),

                Click.on(AccountsOverviewPage.LINK_ACCOUNTS_OVERVIEW),

                WaitUntil.the(RegistroUsuario.CUENTA_INICIAL, isVisible())
                        .forNoMoreThan(10).seconds()
        );

        String cuentaInicial = Text.of(RegistroUsuario.CUENTA_INICIAL)
                .answeredBy(actor)
                .trim();

        actor.remember("CUENTA_INICIAL", cuentaInicial);
        actor.remember("USUARIO", usuario);
        actor.remember("CONTRASENA", contrasena);
    }
}