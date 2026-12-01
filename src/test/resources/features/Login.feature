Feature: Operaciones en Banca en Linea ParaBank

  Background:
    Given El usuario accede al formulario de registro de ParaBank

  Scenario: Registro de cliente
    When completa el registro con datos personales y credenciales unicas
    Then Ver la confirmacion de la cuenta creada
    And se guarda el usuario, la contrasena y el numero de cuenta inicial asignado

  Scenario: Apertura de cuenta de ahorros
    Given el cliente esta registrado en ParaBank
    When abre una cuenta nueva de tipo ahorros desde su cuenta inicial
    Then el saldo de la cuenta origen debe disminuir en el valor del deposito inicial
    And la cuenta nueva debe tener dicho valor como saldo

  Scenario: Transferencia entre cuentas
    Given el cliente esta registrado en ParaBank
    And tiene una cuenta de ahorros abierta desde su cuenta inicial
    When transfiere 100 desde la cuenta inicial hacia la cuenta de ahorros
    Then la cuenta origen debe disminuir en el valor transferido
    And la cuenta destino debe aumentar en el valor transferido