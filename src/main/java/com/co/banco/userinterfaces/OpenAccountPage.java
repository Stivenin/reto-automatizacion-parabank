package com.co.banco.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class OpenAccountPage {

    public static final Target LINK_OPEN_NEW_ACCOUNT = Target.the("enlace Open New Account")
            .located(By.linkText("Open New Account"));

    public static final Target SELECT_TIPO_CUENTA = Target.the("selector tipo de cuenta")
            .located(By.id("type"));

    public static final Target SELECT_CUENTA_ORIGEN = Target.the("selector cuenta origen")
            .located(By.id("fromAccountId"));

    public static final Target TEXTO_DEPOSITO_MINIMO = Target.the("aviso de depósito mínimo")
            .located(By.xpath("//p[contains(.,'must be deposited')]"));

    public static final Target BTN_OPEN_NEW_ACCOUNT = Target.the("botón Open New Account")
            .located(By.xpath("//input[@value='Open New Account']"));

    public static final Target NUEVO_NUMERO_CUENTA = Target.the("número de nueva cuenta creada")
            .located(By.id("newAccountId"));
}