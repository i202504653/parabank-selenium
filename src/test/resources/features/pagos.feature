# Pregunta 3: Pago de servicios (Bill Pay)

@pagos
Feature: Pago de servicios en ParaBank

  Background:
    Given que Ana es un cliente registrado en ParaBank

  @smoke @regresion
  Scenario Outline: Pago exitoso de servicios a un beneficiario
    When realiza el pago de "<monto>" dólares desde su cuenta principal al beneficiario:
      | campo           | valor          |
      | nombre          | <beneficiario> |
      | direccion       | Av. Central 45 |
      | ciudad          | Lima           |
      | estado          | Lima           |
      | codigoPostal    | 15001          |
      | telefono        | 987654321      |
      | cuenta          | 54321          |
      | verificarCuenta | 54321          |
    Then debería ver el título de pago "Bill Payment Complete"
    And debería ver el detalle de pago exitoso para "<beneficiario>" por el monto "<montoFormateado>"

    Examples:
      | beneficiario | monto  | montoFormateado |
      | Luz del Sur  | 120.50 | 120.50          |
      | Sedapal      | 45     | 45.00           |

  @validaciones
  Scenario: Validación cuando las cuentas del beneficiario no coinciden
    When realiza el pago de "30" dólares desde su cuenta principal al beneficiario:
      | campo           | valor       |
      | nombre          | Enel Perú   |
      | direccion       | Av. Norte 9 |
      | ciudad          | Lima        |
      | estado          | Lima        |
      | codigoPostal    | 15002       |
      | telefono        | 912345678   |
      | cuenta          | 54321       |
      | verificarCuenta | 99999       |
    Then debería ver el error de pago "The account numbers do not match."