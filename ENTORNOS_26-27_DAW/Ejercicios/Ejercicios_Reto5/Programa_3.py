edad = int(input("Introduce tu edad: "))
estudiante = input("¿Tienes carnet de estudiante? (True/False): ")
socio = input("¿Eres socio? (True/False): ")
precio = float(input("Introduce el precio de la entrada: "))

descuento = 0

if edad < 12:
    descuento = 40
else:
    if edad < 18:
        descuento = 20
    else:
        if estudiante == "True":
            descuento = 15

        if edad >= 65:
            # CORREGIDO: se suma al descuento anterior en lugar de sobrescribirlo
            descuento = descuento + 25

if socio == "True":
    descuento = descuento + 10

if descuento > 50:
    descuento = 50

# CORREGIDO: se eliminó 'precio = "15"' (convertía el precio en texto y provocaba TypeError)

precio = precio - (precio * descuento / 100)

if precio < 10:
    precio = 10

# CORREGIDO: se eliminó el bloque 'if socio: ... precio - 5' (siempre verdadero con strings y no estaba en el enunciado)

print("El precio final de la entrada es:", precio, "€")
