#include <stdio.h>

int main() {
    int llevaCarnet, puntosCarnet, tipoInfraccion;
    double alcoholemia;
    int multaTotal = 0;
    int puntosRetirados = 0;

    printf("¿Lleva el carnet (1 para si, 0 para no)? ");
    scanf("%d", &llevaCarnet);
    printf("Puntos actuales: ");
    scanf("%d", &puntosCarnet);
    printf("Tasa de alcoholemia: ");
    scanf("%lf", &alcoholemia);
    printf("Tipo de infraccion (1-6): ");
    scanf("%d", &tipoInfraccion);

    if (tipoInfraccion == 1) { puntosRetirados = 6; multaTotal = 200; }
    else if (tipoInfraccion == 2) { puntosRetirados = 4; multaTotal = 200; }
    else if (tipoInfraccion == 3) { puntosRetirados = 4; multaTotal = 200; }
    else if (tipoInfraccion == 4) { puntosRetirados = 6; multaTotal = 500; }
    else if (tipoInfraccion == 5) { puntosRetirados = 6; multaTotal = 500; }
    else if (tipoInfraccion == 6) { puntosRetirados = 4; multaTotal = 200; }

    if (!llevaCarnet) { multaTotal += 100; }
    if (alcoholemia > 0.5) { puntosRetirados += 6; multaTotal += 1000; }
    else if (alcoholemia > 0.25) { puntosRetirados += 4; multaTotal += 500; }

    printf("Puntos retirados: %d\n", puntosRetirados);
    printf("Multa total: %d euros\n", multaTotal);
    return 0;
}