# Constantes de horas por asignatura
HORAS_LENGUAJES: int = 128
HORAS_REDES: int = 192
HORAS_HARDWARE: int = 96
PORCENTAJE_MAXIMO: float = 0.20


def calcular_faltas_maximas(horas: int) -> float:
    """Calcula el máximo de faltas permitidas (20%)."""
    return horas * PORCENTAJE_MAXIMO


def comprobar_faltas() -> None:
    max_lenguajes: float = calcular_faltas_maximas(HORAS_LENGUAJES)
    max_redes: float = calcular_faltas_maximas(HORAS_REDES)
    max_hardware: float = calcular_faltas_maximas(HORAS_HARDWARE)

    print("--- Faltas máximas permitidas (20%) ---")
    print(f"Lenguajes de marcas ({HORAS_LENGUAJES}h): {max_lenguajes} horas")
    print(f"Redes ({HORAS_REDES}h): {max_redes} horas")
    print(f"Hardware ({HORAS_HARDWARE}h): {max_hardware} horas\n")

    entrada: str = input("Introduzca las faltas del alumno en Redes: ")
    faltas_alumno: float = float(entrada)

    if faltas_alumno > max_redes:
        print("El alumno HA SUPERADO el máximo de faltas permitidas.")
    else:
        print("El alumno NO ha superado el máximo de faltas permitidas.")


if __name__ == "__main__":
    comprobar_faltas()