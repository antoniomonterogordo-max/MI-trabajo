IDENTIFICATION DIVISION.
       PROGRAM-ID. EJERCICIO39.

       DATA DIVISION.
       WORKING-STORAGE SECTION.
       01 PRECIO           PIC 9(4)V99.
       01 DINERO           PIC 9(4)V99.
       01 CAMBIO           PIC 9(4)V99.
       01 FALTA            PIC 9(4)V99.
       01 METODO           PIC 9.
       01 PIN-NUM          PIC X(4).
       01 TELEFONO         PIC X(9).

       PROCEDURE DIVISION.
       MAIN-PROCEDURE.
           DISPLAY "Introduzca el precio del articulo (enteros, ej: 0050): ".
           ACCEPT PRECIO.

           DISPLAY "Metodos de pago: 1-Efectivo, 2-Tarjeta, 3-Bizum".
           ACCEPT METODO.

           EVALUATE METODO
               WHEN 2
                   DISPLAY "Introduzca su PIN: "
                   ACCEPT PIN-NUM
                   DISPLAY "Cobro realizado correctamente con tarjeta."
               WHEN 3
                   DISPLAY "Introduzca su numero de telefono: "
                   ACCEPT TELEFONO
                   DISPLAY "Bizum enviado correctamente."
               WHEN 1
                   DISPLAY "Introduzca la cantidad entregada: "
                   ACCEPT DINERO
                   IF DINERO = PRECIO THEN
                       DISPLAY "Ha pagado la cantidad exacta."
                   ELSE IF DINERO > PRECIO THEN
                       COMPUTE CAMBIO = DINERO - PRECIO
                       DISPLAY "Pago aceptado. Se le devuelve cambio."
                   ELSE
                       COMPUTE FALTA = PRECIO - DINERO
                       DISPLAY "Dinero insuficiente."
                   END-IF
               WHEN OTHER
                   DISPLAY "Opción no valida."
           END-EVALUATE.

           STOP RUN.