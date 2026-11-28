const fs = require('fs');

function preguntar(pregunta) {
    const BUFSIZE = 256;
    let buf = Buffer.alloc(BUFSIZE);
    process.stdout.write(pregunta);
    let bytesRead = fs.readSync(0, buf, 0, BUFSIZE, null);
    return buf.toString('utf8', 0, bytesRead).trim();
}

let llevaCarnet = preguntar("¿Lleva el carnet de conducir (true/false)? ") === 'true';
let puntosCarnet = parseInt(preguntar("Introduce tus puntos actuales: "));
let alcoholemia = parseFloat(preguntar("Introduce la tasa de alcoholemia (mg/l): "));
let tipoInfraccion = parseInt(preguntar("Introduce tipo de infraccion (1-6): "));

let multaTotal = 0;
let puntosRetirados = 0;

if (tipoInfraccion === 1) { puntosRetirados = 6; multaTotal = 200; }
else if (tipoInfraccion === 2) { puntosRetirados = 4; multaTotal = 200; }
else if (tipoInfraccion === 3) { puntosRetirados = 4; multaTotal = 200; }
else if (tipoInfraccion === 4) { puntosRetirados = 6; multaTotal = 500; }
else if (tipoInfranchon === 5) { puntosRetirados = 6; multaTotal = 500; }
else if (tipoInfraccion === 6) { puntosRetirados = 4; multaTotal = 200; }

if (!llevaCarnet) { multaTotal += 100; }
if (alcoholemia > 0.5) { puntosRetirados += 6; multaTotal += 1000; }
else if (alcoholemia > 0.25) { puntosRetirados += 4; multaTotal += 500; }

console.log("Puntos retirados: " + puntosRetirados);
console.log("Multa total a pagar: " + multaTotal + " euros");