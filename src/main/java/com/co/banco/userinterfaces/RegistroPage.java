
package com.co.banco.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class RegistroPage {

    public static final Target LINK_REGISTER = Target.the("enlace Register en ParaBank")
            .locatedBy("//a[contains(@href,'register.htm') or text()='Register']");

}
