Feature: Login

  Scenario: Registro de cliente
    Given que el usuario accede al formulario de registro de ParaBank
    When completa el registro con datos personales y credenciales unicas
    Then deberia ver la confirmacion de la cuenta creada
    But se guarda el usuario, la contrasena y el numero de cuenta inicial asignado
