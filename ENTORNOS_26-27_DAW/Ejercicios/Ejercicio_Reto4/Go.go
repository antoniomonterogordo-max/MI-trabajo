package main

import "fmt"

func main() {
    var llevaCarnet bool
    var puntosCarnet int
    var alcoholemia float64
    var tipoInfraccion int

    fmt.Print("¿Lleva el carnet (true/false)? ")
    fmt.Scan(&llevaCarnet)
    fmt.Print("Puntos actuales: ")
    fmt.Scan(&puntosCarnet)
    fmt.Print("Tasa de alcoholemia: ")
    fmt.Scan(&alcoholemia)
    fmt.Print("Tipo de infraccion (1-6): ")
    fmt.Scan(&tipoInfraccion)

    multaTotal := 0
    puntosRetirados := 0

    if tipoInfraccion == 1 {
        puntosRetirados = 6; multaTotal = 200
    } else if tipoInfraccion == 2 {
        puntosRetirados = 4; multaTotal = 200
    } else if tipoInfraccion == 3 {
        puntosRetirados = 4; multaTotal = 200
    } else if tipoInfraccion == 4 {
        puntosRetirados = 6; multaTotal = 500
    } else if tipoInfraccion == 5 {
        puntosRetirados = 6; multaTotal = 500
    } else if tipoInfraccion == 6 {
        puntosRetirados = 4; multaTotal = 200
    }

    if !llevaCarnet {
        multaTotal += 100
    }
    if alcoholemia > 0.5 {
        puntosRetirados += 6; multaTotal += 1000
    } else if alcoholemia > 0.25 {
        puntosRetirados += 4; multaTotal += 500
    }

    fmt.Println("Puntos retirados:", puntosRetirados)
    fmt.Println("Multa total:", multaTotal, "euros")
}