use std::io::{self, Write};

fn main() {
    const TASA_DOLAR: f64 = 1.42;
    const TASA_LIBRA: f64 = 87.13 / 100.0;
    const TASA_YEN: f64 = 113.86;
    const TASA_PESETA: f64 = 166.386;

    print!("Introduzca la cantidad en euros: ");
    io::stdout().flush().unwrap();

    let mut entrada = String::new();
    io::stdin().read_line(&mut entrada).unwrap();
    let euros: f64 = entrada.trim().parse().unwrap_or(0.0);

    let dolares = euros * TASA_DOLAR;
    let libras = euros * TASA_LIBRA;
    let yenes = euros * TASA_YEN;
    let pesetas = euros * TASA_PESETA;

    println!("Dolares: {:.2} $", dolares);
    println!("Libras: {:.2} £", libras);
    println!("Yenes: {:.2} ¥", yenes);
    println!("Pesetas: {:.2} pts", pesetas);
}