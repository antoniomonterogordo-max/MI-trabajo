#include <iostream>
using namespace std;

int main() {
    bool llevaCarnet;
    int puntosCarnet, tipoInfraccion;
    double alcoholemia;
    int multaTotal = 0;
    int puntosRetirados = 0;

    cout << "¿Lleva el carnet (1/0)? ";
    cin >> llevaCarnet;
    cout << "Puntos actuales: ";
    cin >> puntosCarnet;
    cout << "Tasa de alcoholemia: ";
    cin >> alcoholemia;
    cout << "Tipo de infraccion (1-6): ";
    cin >> tipoInfraccion;

    if (tipoInfraccion == 1) { puntosRetirados = 6; multaTotal = 200; }
    else if (tipoInfraccion == 2) { puntosRetirados = 4; multaTotal = 200; }
    else if (tipoInfraccion == 3) { puntosRetirados = 4; multaTotal = 200; }
    else if (tipoInfraccion == 4) { puntosRetirados = 6; multaTotal = 500; }
    else if (tipoInfraccion == 5) { puntosRetirados = 6; multaTotal = 500; }
    else if (tipoInfraccion == 6) { puntosRetirados = 4; multaTotal = 200; }

    if (!llevaCarnet) { multaTotal += 100; }
    if (alcoholemia > 0.5) { puntosRetirados += 6; multaTotal += 1000; }
    else if (alcoholemia > 0.25) { puntosRetirados += 4; multaTotal += 500; }

    cout << "Puntos retirados: " << puntosRetirados << endl;
    cout << "Multa total: " << multaTotal << " euros" << endl;
    return 0;
}