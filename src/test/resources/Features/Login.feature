Feature: Operaciones en Banca en Linea ParaBank

  Background:
    Given que el usuario accede al formulario de registro de ParaBank
    When completa el registro con datos personales y credenciales unicas

  Scenario: Registro de cliente
    Then deberia ver la confirmacion de la cuenta creada
    And se guarda el usuario, la contrasena y el numero de cuenta inicial asignado

  Scenario: Apertura de cuenta de ahorros
    When abre una cuenta nueva de tipo ahorros desde su cuenta inicial
    Then el saldo de la cuenta origen debe disminuir en el valor del deposito inicial
    And la cuenta nueva debe tener dicho valor como saldo

  Scenario: Transferencia entre cuentas
    Given abre una cuenta nueva de tipo ahorros desde su cuenta inicial
    When transfiere 100 desde la cuenta inicial hacia la cuenta de ahorros
    Then la cuenta origen debe disminuir en el valor transferido
    And la cuenta destino debe aumentar en el valor transferido