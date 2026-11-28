import * as readline from 'readline';

const NUMERO: number = 28590;

const rl = readline.createInterface({
    input: process.stdin,
    output: process.stdout
});

rl.question("Introduzca un número entero: ", (entrada: string) => {
    const numUsuario: number = parseInt(entrada, 10);

    if (numUsuario === 0) {
        console.log("El número 0 no puede ser factor de ningún número.");
    } else if (NUMERO % numUsuario === 0) {
        console.log(`El número ${numUsuario} ES un factor de ${NUMERO}.`);
    } else {
        console.log(`El número ${numUsuario} NO es un factor de ${NUMERO}.`);
    }

    rl.close();
});