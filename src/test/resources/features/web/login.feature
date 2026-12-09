# language: es
@web
Característica: Inicio de sesión en SauceDemo
  Como comprador
  Quiero iniciar sesión
  Para ver el catálogo de productos

  @smoke
  Escenario: Un usuario válido accede al catálogo
    Dado que Ana abre SauceDemo
    Cuando Ana inicia sesión como "standard_user"
    Entonces Ana ve el catálogo con 6 productos

  @regression
  Esquema del escenario: Un usuario sin acceso ve un mensaje de error
    Dado que Ana abre SauceDemo
    Cuando Ana inicia sesión como "<usuario>"
    Entonces Ana ve el error "<mensaje>"

    Ejemplos:
      | usuario          | mensaje                                                                   |
      | locked_out_user  | Epic sadface: Sorry, this user has been locked out.                       |
      | usuario_inventado | Epic sadface: Username and password do not match any user in this service |
