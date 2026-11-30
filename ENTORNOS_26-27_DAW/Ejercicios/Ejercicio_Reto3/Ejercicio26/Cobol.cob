IDENTIFICATION DIVISION.
       PROGRAM-ID. EJERCICIO26.
       
       DATA DIVISION.
       WORKING-STORAGE SECTION.
       01 HORAS-REDES       PIC 9(3) VALUE 192.
       01 MAX-REDES         PIC 9(2)V9 VALUE 38.4.
       01 FALTAS-ALUMNO     PIC 9(3)V9.

       PROCEDURE DIVISION.
       MAIN-PROCEDURE.
           DISPLAY "--- Faltas maximas permitidas ---".
           DISPLAY "Lenguajes de marcas: 25.6 horas".
           DISPLAY "Redes: 38.4 horas".
           DISPLAY "Hardware: 19.2 horas".
           
           DISPLAY "Introduzca las faltas del alumno en Redes: ".
           ACCEPT FALTAS-ALUMNO.

           IF FALTAS-ALUMNO > MAX-REDES THEN
               DISPLAY "El alumno HA SUPERADO el maximo de faltas."
           ELSE
               DISPLAY "El alumno NO ha superado el maximo de faltas."
           END-IF.

           STOP RUN.