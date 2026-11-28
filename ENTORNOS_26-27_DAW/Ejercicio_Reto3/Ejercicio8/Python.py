# Constantes (PEP8: nombres en mayúsculas)
FECHA_REUNION = "26 de mayo"
CURSO = "1º de Programación de Aplicaciones Web"
CENTRO = "IES HLanz de Granada"
HORA_PUBLICACION = "20:30"


def mostrar_informacion_evaluacion():
    """Muestra la información de la reunión de evaluación."""
    print(
        f"El viernes día {FECHA_REUNION} tendrá lugar la reunión de "
        f"evaluación del {CURSO} en el {CENTRO}."
    )
    print(
        "Los profesores calificarán al alumnado y se prevé que a las "
        f"{HORA_PUBLICACION} horas las notas estén publicadas en el tablón "
        "de anuncios del centro."
    )


if __name__ == "__main__":
    mostrar_informacion_evaluacion()