#include <iostream>

int main() {
    const int NUMERO = 28590;
    int num_usuario;

    std::cout << "Introduzca un numero entero: ";
    std::cin >> num_usuario;

    if (num_usuario == 0) {
        std::cout << "El numero 0 no puede ser factor de ningun numero." << std::endl;
    } else if (NUMERO % num_usuario == 0) {
        std::cout << "El numero " << num_usuario << " ES un factor de " << NUMERO << "." << std::endl;
    } else {
        std::cout << "El numero " << num_usuario << " NO es un factor de " << NUMERO << "." << std::endl;
    }

    return 0;
}