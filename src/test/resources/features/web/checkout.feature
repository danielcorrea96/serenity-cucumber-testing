# language: es
@web
Característica: Checkout en SauceDemo
  Como comprador
  Quiero completar mi compra
  Para recibir los productos que elegí

  Antecedentes:
    Dado que Luis inició sesión como "standard_user"
    Y Luis agrega al carrito "Sauce Labs Backpack, Sauce Labs Bike Light"

  @smoke
  Escenario: Compra completa
    Cuando Luis hace el checkout con nombre "Luis", apellido "Gomez" y código postal "110111"
    Entonces Luis ve el subtotal "Item total: $39.98"
    Cuando Luis finaliza la compra
    Entonces Luis ve la confirmación "Thank you for your order!"

  @regression
  Escenario: El checkout exige el nombre del comprador
    Cuando Luis hace el checkout con nombre "", apellido "Gomez" y código postal "110111"
    Entonces Luis ve el error de checkout "Error: First Name is required"
