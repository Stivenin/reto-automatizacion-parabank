Feature: Operaciones en Banca en Linea ParaBank

  Scenario: Registro de cliente
    Given que el usuario accede al formulario de registro de ParaBank
    When completa el registro con datos personales y credenciales unicas
    Then deberia ver la confirmacion de la cuenta creada
    And se guarda el usuario, la contrasena y el numero de cuenta inicial asignado

  Scenario: Apertura de cuenta de ahorros
    Given que el usuario accede al formulario de registro de ParaBank
    And completa el registro con datos personales y credenciales unicas
    When abre una cuenta nueva de tipo ahorros desde su cuenta inicial
    Then el saldo de la cuenta origen debe disminuir en el valor del deposito inicial
    And la cuenta nueva debe tener dicho valor como saldo