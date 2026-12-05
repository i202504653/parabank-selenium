@registro
Feature: Registro de clientes en ParaBank

  Background:
    Given que Ana está en la página principal de ParaBank
    When elige la opción de registrarse

  @smoke
  Scenario: Registro exitoso de un nuevo cliente
    When completa el formulario de registro con los siguientes datos:
      | campo        | valor                |
      | nombre       | Ana                  |
      | apellido     | Torres               |
      | direccion    | Av. Javier Prado 123 |
      | ciudad       | Lima                 |
      | estado       | Lima                 |
      | codigoPostal | 15001                |
      | telefono     | 987654321            |
      | ssn          | 123-45-6789          |
      | usuario      | <aleatorio>          |
      | clave        | Clave123*            |
      | confirmacion | Clave123*            |
    Then debería ver el título de bienvenida del usuario registrado
    And debería ver el mensaje de confirmación "Your account was created successfully. You are now logged in."

  @validaciones
  Scenario Outline: Validaciones del formulario de registro
    When completa el formulario de registro con los siguientes datos:
      | campo        | valor          |
      | nombre       | <nombre>       |
      | apellido     | Torres         |
      | direccion    | Av. Arequipa 1 |
      | ciudad       | Lima           |
      | estado       | Lima           |
      | codigoPostal | 15001          |
      | telefono     | 987654321      |
      | ssn          | <ssn>          |
      | usuario      | <aleatorio>    |
      | clave        | Clave123*      |
      | confirmacion | <confirmacion> |
    Then debería ver el mensaje de validación "<mensaje>"

    Examples:
      | nombre | ssn         | confirmacion | mensaje                            |
      |        | 123-45-6789 | Clave123*    | First name is required.            |
      | Ana    |             | Clave123*    | Social Security Number is required.|
      | Ana    | 123-45-6789 | OtraClave99  | Passwords did not match.           |