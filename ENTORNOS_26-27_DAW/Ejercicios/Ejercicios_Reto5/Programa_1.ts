let edad: number;
let finDeSemana: boolean;
let familiaNumerosa: boolean;
let atracciones: number;

edad = Number(prompt("Introduce tu edad:"));
finDeSemana = prompt("¿Es fin de semana? (true/false):") === "true";
familiaNumerosa = prompt("¿Tienes carnet de familia numerosa? (true/false):") === "true";
atracciones = Number(prompt("¿Cuántas atracciones especiales quieres utilizar?"));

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

// CORREGIDO: se quitó "|| edad >= 65" (el 10% adicional solo aplica a menores de 13 en fin de semana)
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

// CORREGIDO: se eliminó el bloque "if (edad < 5) { precio += atracciones * 3 }" que cobraba las atracciones dos veces

if (precio < 0) {
    precio = 0;
}

console.log("Precio final:", precio, "€");
