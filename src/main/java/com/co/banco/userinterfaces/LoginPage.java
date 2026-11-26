package com.co.banco.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class LoginPage {

    public static final Target INPUT_USERNAME = Target.the("campo de usuario")
            .locatedBy("//input[@name='username']");

    public static final Target INPUT_PASSWORD = Target.the("campo de contraseña")
            .locatedBy("//input[@name='password']");

    public static final Target BTN_LOGIN = Target.the("botón de inicio de sesión")
            .locatedBy("//input[@type='submit' and @value='Log In']");
}