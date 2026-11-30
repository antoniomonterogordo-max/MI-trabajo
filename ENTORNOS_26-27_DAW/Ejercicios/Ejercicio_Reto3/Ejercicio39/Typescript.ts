import * as readline from 'readline';

const rl = readline.createInterface({
    input: process.stdin,
    output: process.stdout
});

rl.question("Introduzca el precio del artículo (€): ", (entradaPrecio: string) => {
    const precio: number = parseFloat(entradaPrecio);

    console.log("\nMétodos de pago:");
    console.log("1. Efectivo");
    console.log("2. Tarjeta");
    console.log("3. Bizum");

    rl.question("Seleccione el método de pago (1, 2 o 3): ", (metodo: string) => {
        if (metodo === "2") {
            rl.question("Introduzca su PIN: ", (pin: string) => {
                console.log(`Cobro realizado correctamente con tarjeta: ${precio.toFixed(2)} €`);
                rl.close();
            });
        } else if (metodo === "3") {
            rl.question("Introduzca su número de teléfono: ", (telefono: string) => {
                console.log(`Bizum enviado correctamente al ${telefono} por valor de ${precio.toFixed(2)} €`);
                rl.close();
            });
        } else if (metodo === "1") {
            rl.question("Introduzca la cantidad entregada (€): ", (entradaDinero: string) => {
                const dinero: number = parseFloat(entradaDinero);

                if (dinero === precio) {
                    console.log("Ha pagado la cantidad exacta. ¡Muchas gracias!");
                } else if (dinero > precio) {
                    const cambio: number = dinero - precio;
                    console.log(`Pago aceptado. Debe devolverse de cambio: ${cambio.toFixed(2)} €`);
                } else {
                    const falta: number = precio - dinero;
                    console.log(`Dinero insuficiente. Le faltan por pagar: ${falta.toFixed(2)} €`);
                }
                rl.close();
            });
        } else {
            console.log("Opción de pago no válida.");
            rl.close();
        }
    });
});