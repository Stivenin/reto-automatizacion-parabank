package com.co.banco.runners.Login;


import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/Login.feature",
        snippets = CucumberOptions.SnippetType.CAMELCASE,
        glue = "com.co.banco.stepsdefinitions"

)
public class LoginRunner {
}
