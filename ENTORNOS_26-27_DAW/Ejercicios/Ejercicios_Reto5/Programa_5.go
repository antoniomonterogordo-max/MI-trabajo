package main

import "fmt"

func main() {

	var distancia float64
	var velocidad float64
	var correcto bool
	var falta bool

	fmt.Print("Distancia del lanzamiento: ")
	fmt.Scan(&distancia)

	fmt.Print("Velocidad del lanzamiento: ")
	fmt.Scan(&velocidad)

	fmt.Print("¿El lanzamiento se ha realizado correctamente? (true/false): ")
	fmt.Scan(&correcto)

	fmt.Print("¿El atleta ha cometido una falta? (true/false): ")
	fmt.Scan(&falta)

	resultado := ""

	// CORREGIDO: estructura if / else if / else para que "nulo" no se sobrescriba
	// y texto con tilde: "Lanzamiento inválido"
	if !correcto {
		resultado = "Lanzamiento inválido"
	} else if falta {
		resultado = "Lanzamiento nulo"
	} else {
		if distancia < 20 {
			resultado = "Insuficiente"
		} else if distancia < 30 {
			resultado = "Aceptable"
		} else if distancia < 40 {
			resultado = "Bueno"
		} else {
			resultado = "Excelente"
		}
	}

	fmt.Println(resultado)

	// CORREGIDO: los mensajes adicionales solo salen si el lanzamiento es válido y sin falta
	valido := correcto && !falta

	if valido && distancia > 35 && velocidad > 100 {
		fmt.Println("Lanzamiento destacado")
	}

	if valido && velocidad < 50 {
		fmt.Println("Velocidad baja")
	}
}
