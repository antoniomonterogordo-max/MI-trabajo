#include <iostream>
#include <string>

int main() {
    // Constantes
    const std::string FECHA_REUNION = "26 de mayo";
    const std::string CURSO = "1º de Programación de Aplicaciones Web";
    const std::string CENTRO = "IES HLanz de Granada";
    const std::string HORA_PUBLICACION = "20:30";

    std::cout << "El viernes dia " << FECHA_REUNION 
              << " tendra lugar la reunion de evaluacion del " << CURSO 
              << " en el " << CENTRO << "." << std::endl;

    std::cout << "Los profesores calificaran al alumnado y se preve que a las " 
              << HORA_PUBLICACION 
              << " horas las notas esten publicadas en el tablon de anuncios del centro." 
              << std::endl;

    return 0;
}