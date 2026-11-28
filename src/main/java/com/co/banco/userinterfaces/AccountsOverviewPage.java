package com.co.banco.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class AccountsOverviewPage {

    public static final Target LINK_ACCOUNTS_OVERVIEW = Target.the("enlace Accounts Overview")
            .located(By.linkText("Accounts Overview"));

    public static final Target SALDO_DE_CUENTA = Target.the("saldo de la cuenta {0}")
            .locatedBy("//table[@id='accountTable']//a[text()='{0}']/ancestor::tr/td[2]");
}