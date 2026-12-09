# language: es
@api
Característica: Reservas en Restful-Booker
  Como administrador del hotel
  Quiero crear, consultar, modificar y eliminar reservas
  Para mantener la agenda al día

  @smoke
  Escenario: Crear una reserva y consultarla
    Dado que Bruno creó una reserva para "Ana" "Perez" por 150 dólares
    Cuando Bruno consulta la reserva
    Entonces la respuesta a Bruno tiene el código 200
    Y la reserva de Bruno está a nombre de "Ana" "Perez"
    Y la reserva de Bruno tiene un precio de 150 dólares

  @regression
  Escenario: Cambiar el precio de una reserva
    Dado que Bruno creó una reserva para "Luis" "Gomez" por 100 dólares
    Cuando Bruno cambia el precio de la reserva a 300 dólares
    Entonces la respuesta a Bruno tiene el código 200
    Y la reserva de Bruno tiene un precio de 300 dólares

  @regression
  Escenario: Eliminar una reserva
    Dado que Bruno creó una reserva para "Sara" "Lopez" por 80 dólares
    Cuando Bruno elimina la reserva
    Entonces la respuesta a Bruno tiene el código 201
    Cuando Bruno consulta la reserva
    Entonces la respuesta a Bruno tiene el código 404

  @regression
  Escenario: Consultar una reserva que no existe
    Cuando Bruno consulta la reserva número 999999999
    Entonces la respuesta a Bruno tiene el código 404

  @regression
  Escenario: Credenciales inválidas no entregan token
    Cuando Bruno pide un token con el usuario "admin" y la contraseña "incorrecta"
    Entonces la API le responde a Bruno "Bad credentials"
