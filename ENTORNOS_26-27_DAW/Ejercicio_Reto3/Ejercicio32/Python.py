# Constante
NUMERO: int = 28590


def comprobar_factor() -> None:
    """Pide un número al usuario e indica si es factor de NUMERO."""
    entrada: str = input("Introduzca un número entero: ")
    num_usuario: int = int(entrada)

    if num_usuario == 0:
        print("El número 0 no puede ser factor de ningún número.")
    elif NUMERO % num_usuario == 0:
        print(f"El número {num_usuario} ES un factor de {NUMERO}.")
    else:
        print(f"El número {num_usuario} NO es un factor de {NUMERO}.")


if __name__ == "__main__":
    comprobar_factor()