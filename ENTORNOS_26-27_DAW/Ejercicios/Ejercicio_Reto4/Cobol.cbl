>>SOURCE FORMAT FREE
       IDENTIFICATION DIVISION.
       PROGRAM-ID. EJERCICIO41.
       
       DATA DIVISION.
       WORKING-STORAGE SECTION.
       01 LLEVA-CARNET       PIC X.
       01 PUNTOS-ACTUALES    PIC 99.
       01 TASA-ALCOHOLEMIA   PIC 9V99.
       01 INFRACCION         PIC 9.
       01 MULTA              PIC 9999 VALUE 0.
       01 PUNTOS-RETIRADOS   PIC 99 VALUE 0.

        PROCEDURE DIVISION.
       MAIN-PROCEDURE.
           DISPLAY "¿Lleva el carnet de conducir? (S/N): "
           ACCEPT LLEVA-CARNET
           
           DISPLAY "Cantidad de puntos actuales: "
           ACCEPT PUNTOS-ACTUALES
           
           DISPLAY "Tasa de alcoholemia en mg/l: "
           ACCEPT TASA-ALCOHOLEMIA
           
           DISPLAY "Seleccione la infraccion (1-6): "
           DISPLAY "1-Movil 2-Cinturon 3-Semaforo 4-SentidoContrario 5-Temeraria 6-Agentes"
           ACCEPT INFRACCION

           IF INFRACCION = 1
               MOVE 6 TO PUNTOS-RETIRADOS
               MOVE 200 TO MULTA
           ELSE IF INFRACCION = 2
               MOVE 4 TO PUNTOS-RETIRADOS
               MOVE 200 TO MULTA
           ELSE IF INFRACCION = 3
               MOVE 4 TO PUNTOS-RETIRADOS
               MOVE 200 TO MULTA
           ELSE IF INFRACCION = 4
               MOVE 6 TO PUNTOS-RETIRADOS
               MOVE 500 TO MULTA
           ELSE IF INFRACCION = 5
               MOVE 6 TO PUNTOS-RETIRADOS
               MOVE 500 TO MULTA
           ELSE IF INFRACCION = 6
               MOVE 4 TO PUNTOS-RETIRADOS
               MOVE 200 TO MULTA
           END-IF

           IF LLEVA-CARNET = 'N' OR LLEVA-CARNET = 'n'
               ADD 100 TO MULTA
           END-IF

           IF TASA-ALCOHOLEMIA >= 0.25 AND TASA-ALCOHOLEMIA <= 0.50
               ADD 4 TO PUNTOS-RETIRADOS
               ADD 500 TO MULTA
           ELSE IF TASA-ALCOHOLEMIA > 0.50
               ADD 6 TO PUNTOS-RETIRADOS
               ADD 1000 TO MULTA
           END-IF

           DISPLAY "======================================="
           DISPLAY "Puntos retirados: " PUNTOS-RETIRADOS
           DISPLAY "Multa total:      " MULTA " EUR"
           DISPLAY "======================================="
           
           STOP RUN.
