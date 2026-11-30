import * as readline from 'readline-sync';
console.log("¿Lleva el carnet de conducir? (true/false):");
let llevaCarnet: boolean = readline.keyInSelect(['Sí', 'No'], 'Seleccione:') === 0;

console.log("Cantidad de puntos actuales:");
let puntosActuales: number = parseInt(readline.question());

console.log("Tasa de alcoholemia en mg/l:");
let tasaAlcoholemia: number = parseFloat(readline.question());

console.log("Seleccione la infracción (1-6):");
let infraccion: number = parseInt(readline.question());

let multa: number = 0;
let puntosRetirados: number = 0;

if (infraccion === 1) {
    puntosRetirados = 6; multa = 200;
} else if (infraccion === 2) {
    puntosRetirados = 4; multa = 200;
} else if (infraccion === 3) {
    puntosRetirados = 4; multa = 200;
} else if (infraccion === 4) {
    puntosRetirados = 6; multa = 500;
} else if (infraccion === 5) {
    puntosRetirados = 6; multa = 500;
} else if (infraccion === 6) {
    puntosRetirados = 4; multa = 200;
}

if (!llevaCarnet) {
    multa += 100;
}

if (tasaAlcoholemia >= 0.25 && tasaAlcoholemia <= 0.5) {
    puntosRetirados += 4;
    multa += 500;
} else if (tasaAlcoholemia > 0.5) {
    puntosRetirados += 6;
    multa += 1000;
}

console.log("Puntos retirados: " + puntosRetirados);
console.log("Multa total: " + multa + "€");
