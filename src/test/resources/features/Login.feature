Feature: Login en ACME Bank

  Scenario: Escenario 1 - Login exitoso
    When Ingreso el usuario "admin" y la contrasena "12345"
    And Hago clic en el boton de login
    Then Se muestra el mensaje "Bienvenido, admin"

  Scenario: Escenario 2 - Credenciales invalidas
    When Ingreso el usuario "usuarioX" y la contrasena "claveX"
    And Hago clic en el boton de login
    Then Se muestra el mensaje "Credenciales inválidas"

  Scenario: Escenario 3 - Campos vacios
    When Hago clic en el boton de login
    Then Se muestra el mensaje "Todos los campos son obligatorios"
