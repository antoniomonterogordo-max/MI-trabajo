horas = float(input("¿Cuántas horas ha permanecido el vehículo? "))
edad = int(input("¿Qué edad tiene el conductor? "))
habitual = input("¿Es cliente habitual? (True/False): ") == "True"
electrico = input("¿El vehículo es eléctrico? (True/False): ") == "True"

precio = 0
descuento = 0

if horas < 2:
    precio = 3
elif horas < 5:
    precio = 6
elif horas < 10:
    precio = 10
else:
    precio = 15

if edad < 18:
    descuento = 20
elif edad >= 65:
    descuento = 30
elif edad >= 18:
    descuento = 0

if habitual:
    descuento = descuento + 10

if electrico:
    descuento = descuento + 5

if descuento > 40:
    descuento = 40

precio = precio - (precio * descuento / 100)

# CORREGIDO: se eliminó el bloque final que restaba 1 o 2 € extra (no figuraba en el enunciado)

if precio < 2:
    precio = 2

print("El precio final es:", precio, "€")
