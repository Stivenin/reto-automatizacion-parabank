package com.co.banco.tasks;

import com.co.banco.userinterfaces.RegistroPage;
import com.co.banco.userinterfaces.RegistroUsuario;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static com.co.banco.userinterfaces.RegistroUsuario.MSG_REGISTRO_EXITOSO;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static org.hamcrest.Matchers.containsString;


public class Registro implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        String unico = String.valueOf(System.currentTimeMillis());
        String usuario = "user_" + unico;
        String contrasena = "Pwd" + unico.substring(unico.length() - 6);
        String ssn = unico.substring(unico.length() - 9);

actor.attemptsTo(Click.on(RegistroPage.LINK_REGISTER));
actor.attemptsTo(Enter.theValue("Stiven").into(RegistroUsuario.INPUT_FIRST_NAME));
actor.attemptsTo(Enter.theValue("Infante").into(RegistroUsuario.INPUT_LAST_NAME));
actor.attemptsTo(Enter.theValue("Calle 15 # 8-40").into(RegistroUsuario.INPUT_ADDRESS));
actor.attemptsTo(Enter.theValue("Bogota").into(RegistroUsuario.INPUT_CITY));
actor.attemptsTo(Enter.theValue("Cundinamarca").into(RegistroUsuario.INPUT_STATE));
actor.attemptsTo(Enter.theValue("110111").into(RegistroUsuario.INPUT_ZIP_CODE));
actor.attemptsTo(Enter.theValue("3009876543").into(RegistroUsuario.INPUT_PHONE));
actor.attemptsTo( Enter.theValue("ssn").into(RegistroUsuario.INPUT_SSN));
actor.attemptsTo( Enter.theValue("yinfante2").into(RegistroUsuario.INPUT_USERNAME));
actor.attemptsTo( Enter.theValue("y123456").into(RegistroUsuario.INPUT_PASSWORD));
actor.attemptsTo( Enter.theValue("y123456").into(RegistroUsuario.INPUT_CONFIRM));
actor.attemptsTo(Click.on(RegistroUsuario.BTN_REGISTER));
        actor.attemptsTo(
                WaitUntil.the(
                        RegistroUsuario.CUENTA_INICIAL,
                        isVisible()
                ).forNoMoreThan(10).seconds()
        );

        String cuentaInicial = Text.of(RegistroUsuario.CUENTA_INICIAL).answeredBy(actor).trim();

        actor.remember("usuario", usuario);
        actor.remember("contrasena", contrasena);
        actor.remember("cuentaInicial", cuentaInicial);

        actor.should(
                seeThat(
                        Text.of(MSG_REGISTRO_EXITOSO),
                        containsString("successfully")
                )
        );
    }

public static Registro enterCredentials () {
        return Tasks.instrumented(Registro.class);



    }
}