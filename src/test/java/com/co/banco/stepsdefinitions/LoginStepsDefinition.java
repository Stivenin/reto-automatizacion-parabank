package com.co.banco.stepsdefinitions;

import com.co.banco.questions.SaldoDeCuenta;
import com.co.banco.tasks.AbrirCuentaAhorros;
import com.co.banco.tasks.Registro;
import com.co.banco.userinterfaces.RegistroPage;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.Cast;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.WebDriver;

import java.math.BigDecimal;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class LoginStepsDefinition {

    @Managed
    WebDriver hidDriver;

    @Before
    public void setUp() {
        OnStage.setTheStage(Cast.ofStandardActors());
        OnStage.theActorCalled("Stiven");
        theActorInTheSpotlight().can(BrowseTheWeb.with(hidDriver));
    }

    @Given("que el usuario accede al formulario de registro de ParaBank")
    public void queElUsuarioAccedeAlFormularioDeRegistroDeParaBank() {
        theActorInTheSpotlight().wasAbleTo(
                Open.url("https://parabank.parasoft.com/parabank/index.htm"),
                WaitUntil.the(RegistroPage.LINK_REGISTER, isVisible()).forNoMoreThan(10).seconds()
        );
    }

    @When("completa el registro con datos personales y credenciales unicas")
    public void completaElRegistroConDatosPersonalesYCredencialesUnicas() {
        theActorInTheSpotlight().attemptsTo(
                Registro.enterCredentials()
        );
    }

    @Then("deberia ver la confirmacion de la cuenta creada")
    public void deberiaVerLaConfirmacionDeLaCuentaCreada() {
        String cuentaInicial = theActorInTheSpotlight().recall("CUENTA_INICIAL");
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(cuentaInicial).isNotNull(),
                Ensure.that(cuentaInicial).isNotEmpty()
        );
    }

    @And("se guarda el usuario, la contrasena y el numero de cuenta inicial asignado")
    public void seGuardaElUsuarioLaContrasenaYElNumeroDeCuentaInicialAsignado() {
        String usuario = theActorInTheSpotlight().recall("USUARIO");
        String contrasena = theActorInTheSpotlight().recall("CONTRASENA");
        String cuentaInicial = theActorInTheSpotlight().recall("CUENTA_INICIAL");

        theActorInTheSpotlight().attemptsTo(
                Ensure.that(usuario).isNotEmpty(),
                Ensure.that(contrasena).isNotEmpty(),
                Ensure.that(cuentaInicial).isNotEmpty()
        );
    }

    @When("abre una cuenta nueva de tipo ahorros desde su cuenta inicial")
    public void abrirCuentaAhorros() {
        theActorInTheSpotlight().attemptsTo(
                AbrirCuentaAhorros.desdeCuentaInicial()
        );
    }

    @Then("el saldo de la cuenta origen debe disminuir en el valor del deposito inicial")
    public void validarDescuentoCuentaOrigen() {
        String cuentaInicial = theActorInTheSpotlight().recall("CUENTA_INICIAL");
        BigDecimal saldoAntes = theActorInTheSpotlight().recall("SALDO_INICIAL_CUENTA_1");
        BigDecimal deposito = theActorInTheSpotlight().recall("DEPOSITO_APERTURA");

        BigDecimal saldoEsperado = saldoAntes.subtract(deposito);
        BigDecimal saldoActual = SaldoDeCuenta.numero(cuentaInicial).answeredBy(theActorInTheSpotlight());

        theActorInTheSpotlight().attemptsTo(
                Ensure.that(saldoActual).isEqualTo(saldoEsperado)
        );
    }

    @And("la cuenta nueva debe tener dicho valor como saldo")
    public void validarSaldoCuentaNueva() {
        String cuentaAhorros = theActorInTheSpotlight().recall("CUENTA_AHORROS");
        BigDecimal deposito = theActorInTheSpotlight().recall("DEPOSITO_APERTURA");
        BigDecimal saldoActualNueva = SaldoDeCuenta.numero(cuentaAhorros).answeredBy(theActorInTheSpotlight());

        theActorInTheSpotlight().attemptsTo(
                Ensure.that(deposito).isGreaterThan(BigDecimal.ZERO),
                Ensure.that(saldoActualNueva).isEqualTo(deposito)
        );
    }
}