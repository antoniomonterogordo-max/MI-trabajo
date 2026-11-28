package main

import (
	"fmt"
)

func main() {
	const TASA_DOLAR = 1.42
	const TASA_LIBRA = 87.13 / 100.0
	const TASA_YEN = 113.86
	const TASA_PESETA = 166.386

	var euros float64
	fmt.Print("Introduzca la cantidad en euros: ")
	fmt.Scanln(&euros)

	dolares := euros * TASA_DOLAR
	libras := euros * TASA_LIBRA
	yenes := euros * TASA_YEN
	pesetas := euros * TASA_PESETA

	fmt.Printf("Dolares: %.2f $\n", dolares)
	fmt.Printf("Libras: %.2f £\n", libras)
	fmt.Printf("Yenes: %.2f ¥\n", yenes)
	fmt.Printf("Pesetas: %.2f pts\n", pesetas)
}