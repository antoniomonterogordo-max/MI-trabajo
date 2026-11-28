#include <stdio.h>

int main() {
    const int HORAS_LENGUAJES = 128;
    const int HORAS_REDES = 192;
    const int HORAS_HARDWARE = 96;
    const float PORCENTAJE_MAXIMO = 0.20f;

    float max_lenguajes = HORAS_LENGUAJES * PORCENTAJE_MAXIMO;
    float max_redes = HORAS_REDES * PORCENTAJE_MAXIMO;
    float max_hardware = HORAS_HARDWARE * PORCENTAJE_MAXIMO;

    printf("--- Faltas maximas permitidas (20%%) ---\n");
    printf("Lenguajes de marcas (%dh): %.1f horas\n", HORAS_LENGUAJES, max_lenguajes);
    printf("Redes (%dh): %.1f horas\n", HORAS_REDES, max_redes);
    printf("Hardware (%dh): %.1f horas\n\n", HORAS_HARDWARE, max_hardware);

    float faltas_alumno;
    printf("Introduzca las faltas del alumno en Redes: ");
    scanf("%f", &faltas_alumno);

    if (faltas_alumno > max_redes) {
        printf("El alumno HA SUPERADO el maximo de faltas permitidas.\n");
    } else {
        printf("El alumno NO ha superado el maximo de faltas permitidas.\n");
    }

    return 0;
}