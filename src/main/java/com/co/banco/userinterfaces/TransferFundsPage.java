package com.co.banco.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class TransferFundsPage {

    public static final Target LINK_TRANSFER_FUNDS = Target.the("enlace Transfer Funds")
            .located(By.linkText("Transfer Funds"));

    public static final Target INPUT_AMOUNT = Target.the("monto de la transferencia")
            .located(By.id("amount"));

    public static final Target SELECT_FROM_ACCOUNT = Target.the("cuenta origen")
            .located(By.id("fromAccountId"));

    public static final Target SELECT_TO_ACCOUNT = Target.the("cuenta destino")
            .located(By.id("toAccountId"));

    public static final Target BTN_TRANSFER = Target.the("botón Transferir")
            .located(By.xpath("//input[@value='Transfer']"));

    public static final Target MSG_TRANSFER_SUCCESS = Target.the("mensaje de transferencia exitosa")
            .located(By.id("showResult"));
}