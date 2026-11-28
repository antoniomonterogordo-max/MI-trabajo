use std::io;

fn read_input<T: std::str::FromStr>() -> T {
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().parse().ok().unwrap()
}

fn main() {
    println!("¿Lleva el carnet (true/false)?");
    let lleva_carnet: bool = read_input();
    println!("Puntos actuales:");
    let puntos_carnet: i32 = read_input();
    println!("Tasa de alcoholemia:");
    let alcoholemia: f64 = read_input();
    println!("Tipo de infraccion (1-6):");
    let tipo_infraccion: i32 = read_input();

    // 1. Usamos una estructura match que es más limpia en Rust para asignar los valores iniciales
    let (mut puntos_retirados, mut multa_total) = match tipo_infraccion {
        1 => (6, 200),
        2 => (4, 200),
        3 => (4, 200),
        4 => (6, 500),
        5 => (6, 500),
        6 => (4, 200),
        _ => (0, 0), // Caso por defecto si introducen un número que no es 1-6
    };

    if !lleva_carnet {
        multa_total += 100;
    }
    
    if alcoholemia > 0.5 {
        puntos_retirados += 6; 
        multa_total += 1000;
    } else if alcoholemia > 0.25 {
        puntos_retirados += 4; 
        multa_total += 500;
    }

    // 2. Calculamos los puntos restantes usando la variable 'puntos_carnet' que antes se ignoraba
    let puntos_finales = puntos_carnet - puntos_retirados;

    // 3. Imprimimos los resultados para que el compilador vea que las variables se utilizan
    println!("\n--- RESULTADO DE LA DENUNCIA ---");
    println!("Multa total económica: {}€", multa_total);
    println!("Puntos retirados por la infracción: {}", puntos_retirados);
    println!("Puntos restantes en el carnet: {}", puntos_finales.max(0)); 
}