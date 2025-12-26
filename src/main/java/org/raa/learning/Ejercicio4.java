package org.raa.learning;
/*
Cajero Automático (Bucle while y Scanner) Simula un cajero.
El programa empieza con un saldo de 1000€.
Debe mostrar un menú repetidamente con un bucle while (o do-while):

    1. Ingresar dinero

    2. Retirar dinero (Comprobar si hay saldo suficiente antes de restar)

    3. Consultar saldo

    4. Salir El bucle no debe detenerse hasta que el usuario elija la opción 4.


 En el caso de que se consulte el saldo + de 3 veces,
 el programa debe acabar automáticamente

 */
public class Ejercicio4 {

    public static void main(String[] args) {

        double saldoInicial = 0;
        do {
            System.out.println("===== MENU DEL PROGRAMA =====");
            System.out.println("1. Ingresar dinero");
            System.out.println("2. Retirar dinero");
            System.out.println("3. Consultar saldo");
            System.out.println("4. Salir");
            // Pedir por teclado la opción

            // Comprobar qué opción se ha introducido y programarla
            // para la opción 4 utilizar alguna sentencia que permita romper el bucle infinito.
        }while (true);
    }
}
