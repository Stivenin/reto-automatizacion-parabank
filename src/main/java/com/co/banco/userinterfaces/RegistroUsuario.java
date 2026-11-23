package com.co.banco.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class RegistroUsuario {

    public static final Target INPUT_FIRST_NAME = Target.the("Ingresar Segundo Nombre")
            .locatedBy("//input[@id='customer.firstName']");

    public static final Target INPUT_LAST_NAME = Target.the("Ingresar Apellido")
            .locatedBy("//input[@id='customer.lastName']");

    public static final Target INPUT_ADDRESS = Target.the("Campo Direccion")
            .locatedBy("//input[@id='customer.address.street']");

    public static final Target INPUT_CITY = Target.the("campo Ciudad")
            .locatedBy("//input[@id='customer.address.city']");
    public static final Target INPUT_STATE = Target.the("campo Departamento")
            .locatedBy("//input[@id='customer.address.state']");

    public static final Target INPUT_ZIP_CODE = Target.the("campo Zip Code")
            .locatedBy("//input[@id='customer.address.zipCode']");

    public static final Target INPUT_PHONE = Target.the("campo Phone #")
            .locatedBy("//input[@id='customer.phoneNumber']");

    public static final Target INPUT_SSN = Target.the("campo SSN")
            .locatedBy("//input[@id='customer.ssn']");

    public static final Target INPUT_USERNAME = Target.the("Campo Usuario")
            .locatedBy("//input[@id='customer.username']");

    public static final Target INPUT_PASSWORD = Target.the("Campo Password")
            .locatedBy("//input[@id='customer.password']");

    public static final Target INPUT_CONFIRM = Target.the("Campo Confirmar Password")
            .locatedBy("//input[@id='repeatedPassword']");

    public static final Target BTN_REGISTER = Target.the("boton Registrar")
            .locatedBy("//input[@type='submit' and @value='Register']");

    public static final Target LINK_ACCOUNTS_OVERVIEW = Target.the("enlace Accounts Overview")
            .locatedBy("//a[@href='overview.htm']");

    public static final Target CUENTA_INICIAL = Target.the("numero de cuenta inicial asignada")
            .locatedBy("//table[@id='accountTable']/tbody/tr[1]/td[1]/a");

    public static final Target MSG_REGISTRO_EXITOSO =
            Target.the("mensaje de registro exitoso")
                    .locatedBy("//div[@id='rightPanel']/p");


}