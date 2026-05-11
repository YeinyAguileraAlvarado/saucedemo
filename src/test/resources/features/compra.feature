Feature: Compra en SauceDemo

  Scenario: Compra exitosa de productos

    Given que el usuario abre SauceDemo

    When inicia sesion con credenciales validas

    And agrega dos productos al carrito

    And visualiza el carrito

    And completa el formulario de compra

    Then finaliza la compra exitosamente