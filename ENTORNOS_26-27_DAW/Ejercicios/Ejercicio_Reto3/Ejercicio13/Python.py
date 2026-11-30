# Constantes de cambio (PEP8: nombres en MAYÚSCULAS)
TASA_DOLAR = 1.42
TASA_LIBRA = 87.13 / 100.0
TASA_YEN = 113.86
TASA_PESETA = 166.386


def calcular_cambio():
    # Pedir datos por teclado (devuelve un texto/String)
    entrada = input("Introduzca la cantidad en euros: ")

    # Conversión de texto a número decimal (float)
    euros = float(entrada)

    # Operaciones matemáticas
    dolares = euros * TASA_DOLAR
    libras = euros * TASA_LIBRA
    yenes = euros * TASA_YEN
    pesetas = euros * TASA_PESETA

    # Mostrar resultados por pantalla formateados a 2 decimales
    print(f"Dolares: {dolares:.2f} $")
    print(f"Libras: {libras:.2f} £")
    print(f"Yenes: {yenes:.2f} ¥")
    print(f"Pesetas: {pesetas:.2f} pts")


if __name__ == "__main__":
    calcular_cambio()