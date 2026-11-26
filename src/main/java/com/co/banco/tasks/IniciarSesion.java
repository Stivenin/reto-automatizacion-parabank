
package com.co.banco.tasks;

import com.co.banco.DatosCompartidos;
import com.co.banco.userinterfaces.LoginPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class IniciarSesion implements Task {

    public static IniciarSesion conCredencialesRegistradas() {
        return Tasks.instrumented(IniciarSesion.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        String usuario = DatosCompartidos.usuario;
        String contrasena = DatosCompartidos.contrasena;

        if (usuario == null || contrasena == null) {
            throw new IllegalStateException(
                    "No existen credenciales guardadas del escenario de registro."
            );
        }

        actor.attemptsTo(
                WaitUntil.the(LoginPage.INPUT_USERNAME, isVisible())
                        .forNoMoreThan(10).seconds(),

                Enter.theValue(usuario).into(LoginPage.INPUT_USERNAME),
                Enter.theValue(contrasena).into(LoginPage.INPUT_PASSWORD),
                Click.on(LoginPage.BTN_LOGIN)
        );
    }
}
