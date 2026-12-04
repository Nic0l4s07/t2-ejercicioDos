Feature: Login en ACME Bank

  Scenario: Escenario 1 - Login exitoso
    When Ingreso el usuario "admin" y la contrasena "12345"
    And Hago clic en el boton de login
    Then Se muestra el mensaje "Bienvenido, admin"
