#include <iostream>
using namespace std;

int main()
{
    int noches;
    int edad;
    int miembro;
    double precioNoche;
    double descuento = 0;
    double precioFinal;

    cout << "Numero de noches: ";
    cin >> noches;

    cout << "Edad del cliente: ";
    cin >> edad;

    cout << "¿Es miembro? (1 = si, 0 = no): ";
    cin >> miembro;

    cout << "Precio por noche: ";
    cin >> precioNoche;

    if (edad < 18)
    {
        descuento = 20;
    }
    else
    {
        if (edad >= 65)
        {
            descuento = 15;
        }
        else
        {
            descuento = 0;
        }
    }

    // CORREGIDO: era "miembro = 1" (asignación); ahora es una comparación
    if (miembro == 1)
    {
        descuento = descuento + 10;
    }

    if (noches >= 7)
    {
        descuento = descuento + 5;
    }

    if (descuento > 30)
    {
        descuento = 30;
    }

    precioFinal = noches * precioNoche;

    if (descuento > 0)
    {
        precioFinal = precioFinal * (100 - descuento) / 100;
    }

    if (precioFinal < 100)
    {
        precioFinal = 100;
    }

    // CORREGIDO: se eliminó el bloque "noches > 10 && miembro == 1 -> precioFinal - 20" (no figuraba en el enunciado)

    cout << "Precio final: " << precioFinal << " euros" << endl;

    return 0;
}
