main :: IO ()
main = do
    putStrLn "¿Lleva el carnet de conducir? (True/False):"
    carnetStr <- getLine
    let llevaCarnet = read carnetStr :: Bool

    putStrLn "Tasa de alcoholemia en mg/l:"
    alcStr <- getLine
    let tasaAlcoholemia = read alcStr :: Double

    putStrLn "Seleccione la infraccion (1-6):"
    infStr <- getLine
    let infraccion = read infStr :: Int

    -- Evaluar la infracción principal usando condicionales del Tema 1
    let (puntosBase, multaBase) = 
            if infraccion == 1 then (6, 200)
            else if infraccion == 2 then (4, 200)
            else if infraccion == 3 then (4, 200)
            else if infraccion == 4 then (6, 500)
            else if infraccion == 5 then (6, 500)
            else if infraccion == 6 then (4, 200)
            else (0, 0)

    -- Penalización por no llevar carnet
    let multaConCarnet = if not llevaCarnet then multaBase + 100 else multaBase

    -- Penalización por alcoholemia
    let (puntosFinales, multaFinal) =
            if tasaAlcoholemia >= 0.25 && tasaAlcoholemia <= 0.50
                then (puntosBase + 4, multaConCarnet + 500)
            else if tasaAlcoholemia > 0.50
                then (puntosBase + 6, multaConCarnet + 1000)
            else (puntosBase, multaConCarnet)

    putStrLn "======================================="
    putStrLn ("Puntos retirados: " ++ show puntosFinales)
    putStrLn ("Multa total:      " ++ show multaFinal ++ " euros")
    putStrLn "======================================="
