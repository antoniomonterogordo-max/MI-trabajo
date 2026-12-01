import * as readline from "readline";

const rl = readline.createInterface({
    input: process.stdin,
    output: process.stdout,
});

function preguntar(texto: string): Promise<string> {
    return new Promise((resolve) => rl.question(texto, resolve));
}

async function main() {
    const edad: number = Number(await preguntar("Introduce tu edad: "));
    const finDeSemana: boolean = (await preguntar("¿Es fin de semana? (true/false): ")) === "true";
    const familiaNumerosa: boolean = (await preguntar("¿Tienes carnet de familia numerosa? (true/false): ")) === "true";
    const atracciones: number = Number(await preguntar("¿Cuántas atracciones especiales quieres utilizar? "));
    rl.close();

    let precio: number;
    let descuento: number = 0;

    if (edad < 5) {
        precio = 0;
    } else {
        if (edad <= 12) {
            precio = 15;
        } else {
            if (edad < 18) {
                precio = 20;
            } else {
                if (edad >= 65) {
                    precio = 18;
                } else {
                    precio = 30;
                }
            }
        }
    }

    if (familiaNumerosa) {
        descuento = 20;
    }

    if (edad < 13 && finDeSemana) {
        descuento = descuento + 10;
    }

    if (edad >= 65 && finDeSemana) {
        descuento = descuento + 15;
    }

    precio = precio - precio * descuento / 100;

    if (atracciones >= 3) {
        precio = precio + atracciones * 3;
    } else {
        precio = precio + atracciones * 4;
    }

    if (precio < 0) {
        precio = 0;
    }

    console.log("Precio final:", precio, "€");
}

main();