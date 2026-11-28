def procesar_pago() -> None:
    precio_str: str = input("Introduzca el precio del artículo (€): ")
    precio: float = float(precio_str)

    print("\nMétodos de pago:")
    print("1. Efectivo")
    print("2. Tarjeta")
    print("3. Bizum")
    metodo: str = input("Seleccione el método de pago (1, 2 o 3): ")

    if metodo == "2":
        pin: str = input("Introduzca su PIN: ")
        print(f"Cobro realizado correctamente con tarjeta: {precio:.2f} €")
    elif metodo == "3":
        telefono: str = input("Introduzca su número de teléfono: ")
        print(
            f"Bizum enviado correctamente al {telefono} por valor de "
            f"{precio:.2f} €"
        )
    elif metodo == "1":
        dinero_str: str = input("Introduzca la cantidad entregada (€): ")
        dinero: float = float(dinero_str)

        if dinero == precio:
            print("Ha pagado la cantidad exacta. ¡Muchas gracias!")
        elif dinero > precio:
            cambio: float = dinero - precio
            print(f"Pago aceptado. Debe devolverse de cambio: {cambio:.2f} €")
        else:
            falta: float = precio - dinero
            print(f"Dinero insuficiente. Le faltan por pagar: {falta:.2f} €")
    else:
        print("Opción de pago no válida.")


if __name__ == "__main__":
    procesar_pago()