use std::io::{self, Write};

fn main() {
    print!("Introduzca el precio del artículo (€): ");
    io::stdout().flush().unwrap();

    let mut entrada = String::new();
    io::stdin().read_line(&mut entrada).unwrap();
    let precio: f64 = entrada.trim().parse().unwrap_or(0.0);

    println!("\nMétodos de pago:");
    println!("1. Efectivo");
    println!("2. Tarjeta");
    println!("3. Bizum");
    print!("Seleccione el método de pago (1, 2 o 3): ");
    io::stdout().flush().unwrap();

    let mut metodo = String::new();
    io::stdin().read_line(&mut metodo).unwrap();

    match metodo.trim() {
        "2" => {
            print!("Introduzca su PIN: ");
            io::stdout().flush().unwrap();
            let mut pin = String::new();
            io::stdin().read_line(&mut pin).unwrap();
            println!("Cobro realizado correctamente con tarjeta: {:.2} €", precio);
        }
        "3" => {
            print!("Introduzca su número de teléfono: ");
            io::stdout().flush().unwrap();
            let mut telefono = String::new();
            io::stdin().read_line(&mut telefono).unwrap();
            println!("Bizum enviado correctamente al {} por valor de {:.2} €", telefono.trim(), precio);
        }
        "1" => {
            print!("Introduzca la cantidad entregada (€): ");
            io::stdout().flush().unwrap();
            let mut dinero_str = String::new();
            io::stdin().read_line(&mut dinero_str).unwrap();
            let dinero: f64 = dinero_str.trim().parse().unwrap_or(0.0);

            if dinero == precio {
                println!("Ha pagado la cantidad exacta. ¡Muchas gracias!");
            } else if dinero > precio {
                let cambio = dinero - precio;
                println!("Pago aceptado. Debe devolverse de cambio: {:.2} €", cambio);
            } else {
                let falta = precio - dinero;
                println!("Dinero insuficiente. Le faltan por pagar: {:.2} €", falta);
            }
        }
        _ => println!("Opción de pago no válida."),
    }
}