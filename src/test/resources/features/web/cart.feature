# language: es
@web
Característica: Catálogo y carrito de SauceDemo
  Como comprador
  Quiero ordenar el catálogo y llenar mi carrito
  Para comprar los productos que me interesan

  Antecedentes:
    Dado que Ana inició sesión como "standard_user"

  @smoke
  Escenario: Agregar productos al carrito
    Cuando Ana agrega al carrito "Sauce Labs Backpack, Sauce Labs Bike Light"
    Entonces el contador del carrito de Ana muestra 2
    Cuando Ana abre el carrito
    Entonces el carrito de Ana contiene "Sauce Labs Backpack, Sauce Labs Bike Light"

  @regression
  Escenario: Quitar un producto del carrito
    Cuando Ana agrega al carrito "Sauce Labs Backpack, Sauce Labs Onesie"
    Y Ana quita del carrito "Sauce Labs Backpack"
    Entonces el contador del carrito de Ana muestra 1

  @regression
  Escenario: Ordenar el catálogo por precio de menor a mayor
    Cuando Ana ordena el catálogo por precio de menor a mayor
    Entonces los precios del catálogo de Ana están en orden ascendente

  @regression
  Escenario: Ordenar el catálogo por precio de mayor a menor
    Cuando Ana ordena el catálogo por precio de mayor a menor
    Entonces los precios del catálogo de Ana están en orden descendente
