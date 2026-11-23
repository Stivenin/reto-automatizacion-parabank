package com.co.banco.stepsdefinitions;


import com.co.banco.tasks.Registro;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.Cast;
import net.serenitybdd.screenplay.actors.OnStage;
import org.openqa.selenium.WebDriver;

public class LoginStepsDefinition {

    @Managed
    WebDriver hidDriver;

    @Before
    public void setUp() {
      OnStage.setTheStage(Cast.ofStandardActors());
      OnStage.theActorCalled("Stiven");
      OnStage.theActorInTheSpotlight().can(BrowseTheWeb.with(hidDriver));
    }

    @Given("que el usuario accede al formulario de registro de ParaBank")
    public void queElUsuarioAccedeAlFormularioDeRegistroDeParaBank() {

        OnStage.theActorInTheSpotlight().wasAbleTo(Open.url("https://parabank.parasoft.com/parabank/index.htm"));
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
    @When("completa el registro con datos personales y credenciales unicas")
    public void completaElRegistroConDatosPersonalesYCredencialesUnicas() {
OnStage.theActorInTheSpotlight().attemptsTo(Registro.enterCredentials());

    }
    @Then("deberia ver la confirmacion de la cuenta creada")
    public void deberiaVerLaConfirmacionDeLaCuentaCreada() {
    }
    @Then("se guarda el usuario, la contrasena y el numero de cuenta inicial asignado")
    public void seGuardaElUsuarioLaContrasenaYElNumeroDeCuentaInicialAsignado()


    {

    }


}
