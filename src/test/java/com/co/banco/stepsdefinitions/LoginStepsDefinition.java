package com.co.banco.stepsdefinitions;

import com.co.banco.questions.SaldoDeCuenta;
import com.co.banco.tasks.AbrirCuentaAhorros;
import com.co.banco.tasks.ConsultarCuentas;
import com.co.banco.tasks.Registro;
import com.co.banco.tasks.TransferirFondos;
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
    WebDriver hisDriver;

    @Before
    public void setUp() {
        OnStage.setTheStage(Cast.ofStandardActors());
        OnStage.theActorCalled("Stiven").can(BrowseTheWeb.with(hisDriver));
    }

    @Given("El usuario accede al formulario de registro de ParaBank")
    public void accederAlPortal() {
        theActorInTheSpotlight().wasAbleTo(
                Open.url("https://parabank.parasoft.com/parabank/index.htm"),
                WaitUntil.the(RegistroPage.LINK_REGISTER, isVisible())
                        .forNoMoreThan(10).seconds()
        );
    }
    @Given("el cliente esta registrado en ParaBank")
    public void clienteRegistrado() {
        completarRegistro();
        validarCuentaCreada();
    }

    @Given("tiene una cuenta de ahorros abierta desde su cuenta inicial")
    public void cuentaAhorrosAbierta() {
        abrirCuentaAhorros();
    }

    @When("completa el registro con datos personales y credenciales unicas")
    public void completarRegistro() {
        theActorInTheSpotlight().attemptsTo(Registro.enterCredentials());
    }

    @Then("Ver la confirmacion de la cuenta creada")
    public void validarCuentaCreada() {
        String cuentaInicial = theActorInTheSpotlight().recall("CUENTA_INICIAL");

        theActorInTheSpotlight().attemptsTo(
                Ensure.that(cuentaInicial).isNotEmpty()
        );
    }

    @And("se guarda el usuario, la contrasena y el numero de cuenta inicial asignado")
    public void validarDatosGuardados() {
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
        theActorInTheSpotlight().attemptsTo(AbrirCuentaAhorros.desdeCuentaInicial());
    }

    @Then("el saldo de la cuenta origen debe disminuir en el valor del deposito inicial")
    public void validarDescuentoCuentaOrigen() {
        BigDecimal saldoAntes = theActorInTheSpotlight().recall("SALDO_INICIAL_CUENTA_1");
        BigDecimal deposito = theActorInTheSpotlight().recall("DEPOSITO_APERTURA");

        validarSaldo("CUENTA_INICIAL", saldoAntes.subtract(deposito));
    }

    @And("la cuenta nueva debe tener dicho valor como saldo")
    public void validarSaldoCuentaNueva() {
        BigDecimal deposito = theActorInTheSpotlight().recall("DEPOSITO_APERTURA");

        validarSaldo("CUENTA_AHORROS", deposito);
    }

    @When("transfiere {int} desde la cuenta inicial hacia la cuenta de ahorros")
    public void transferirFondos(Integer monto) {
        theActorInTheSpotlight().attemptsTo(
                TransferirFondos.porValor(BigDecimal.valueOf(monto))
        );
    }

    @Then("la cuenta origen debe disminuir en el valor transferido")
    public void validarCuentaOrigenTransferencia() {
        BigDecimal saldoAntes = theActorInTheSpotlight().recall("SALDO_ORIGEN_ANTES");
        BigDecimal monto = theActorInTheSpotlight().recall("MONTO_TRANSFERENCIA");

        validarSaldo("CUENTA_INICIAL", saldoAntes.subtract(monto));
    }

    @And("la cuenta destino debe aumentar en el valor transferido")
    public void validarCuentaDestinoTransferencia() {
        BigDecimal saldoAntes = theActorInTheSpotlight().recall("SALDO_DESTINO_ANTES");
        BigDecimal monto = theActorInTheSpotlight().recall("MONTO_TRANSFERENCIA");

        validarSaldo("CUENTA_AHORROS", saldoAntes.add(monto));
    }

    private void validarSaldo(String claveCuenta, BigDecimal saldoEsperado) {
        String cuenta = theActorInTheSpotlight().recall(claveCuenta);

        theActorInTheSpotlight().attemptsTo(ConsultarCuentas.hastaVer(cuenta));

        BigDecimal saldoActual = SaldoDeCuenta.numero(cuenta)
                .answeredBy(theActorInTheSpotlight());

        theActorInTheSpotlight().attemptsTo(
                Ensure.that(saldoActual).isEqualTo(saldoEsperado.setScale(2))
        );
    }
}