// Constantes con tipos explícitos
const FECHA_REUNION: string = "26 de mayo";
const CURSO: string = "1º de Programación de Aplicaciones Web";
const CENTRO: string = "IES HLanz de Granada";
const HORA_PUBLICACION: string = "20:30";

function mostrarInformacionEvaluacion(): void {
    console.log(
        `El viernes día ${FECHA_REUNION} tendrá lugar la reunión de evaluación del ${CURSO} en el ${CENTRO}.`
    );
    console.log(
        `Los profesores calificarán al alumnado y se prevé que a las ${HORA_PUBLICACION} horas las notas estén publicadas en el tablón de anuncios del centro.`
    );
}

mostrarInformacionEvaluacion();