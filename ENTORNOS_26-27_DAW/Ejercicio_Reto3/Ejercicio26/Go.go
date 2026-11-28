package main

import (
	"fmt"
)

func main() {
	// Constantes con las horas de cada asignatura
	const horasLenguajes = 128
	const horasRedes = 192
	const horasHardware = 96
	const porcentajeMaximo = 0.20

	// Cálculo del máximo de faltas permitidas (20%)
	maxLenguajes := float64(horasLenguajes) * porcentajeMaximo
	maxRedes := float64(horasRedes) * porcentajeMaximo
	maxHardware := float64(horasHardware) * porcentajeMaximo

	// Muestra la información de faltas máximas
	fmt.Println("--- Faltas máximas permitidas (20%) ---")
	fmt.Printf("Lenguajes de marcas (%dh): %.1f horas\n", horasLenguajes, maxLenguajes)
	fmt.Printf("Redes (%dh): %.1f horas\n", horasRedes, maxRedes)
	fmt.Printf("Hardware (%dh): %.1f horas\n\n", horasHardware, maxHardware)

	// Pide las faltas por teclado
	var faltasAlumno float64
	fmt.Print("Introduzca las faltas del alumno en Redes: ")
	fmt.Scanln(&faltasAlumno)

	// Estructura condicional if-else
	if faltasAlumno > maxRedes {
		fmt.Println("El alumno HA SUPERADO el máximo de faltas permitidas.")
	} else {
		fmt.Println("El alumno NO ha superado el máximo de faltas permitidas.")
	}
}