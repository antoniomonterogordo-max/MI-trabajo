"use strict";
let edad;
let finDeSemana;
let familiaNumerosa;
let atracciones;
edad = Number(prompt("Introduce tu edad:"));
finDeSemana = prompt("¿Es fin de semana? (true/false):") === "true";
familiaNumerosa = prompt("¿Tienes carnet de familia numerosa? (true/false):") === "true";
atracciones = Number(prompt("¿Cuántas atracciones especiales quieres utilizar?"));
let precio;
let descuento = 0;
if (edad < 5) {
    precio = 0;
}
else {
    if (edad <= 12) {
        precio = 15;
    }
    else {
        if (edad < 18) {
            precio = 20;
        }
        else {
            if (edad >= 65) {
                precio = 18;
            }
            else {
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
}
else {
    precio = precio + atracciones * 4;
}
if (precio < 0) {
    precio = 0;
}
console.log("Precio final:", precio, "€");
