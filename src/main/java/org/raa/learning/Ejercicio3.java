package org.raa.learning;


import java.util.Arrays;

/*
Dado un array de enteros int[] numeros = {1, 2, 3, 4, 5},
escribe un programa que invierta el orden de los elementos
dentro del mismo array (sin crear uno nuevo auxiliar).
El resultado debe ser {5, 4, 3, 2, 1}

Debes implementar el métdo invertirArray, para que sea genérico para cualquier array.
Puedes hacerlo con un array auxiliar, pero intenta pensar como hacerlo sin uno auxiliar.
 */
public class Ejercicio3 {

    public static int[] invertirArray(int[] array){
        // ojo! inicializa el array a la longitud correcta
        int[] arrayInvertido = new int[0];


        return arrayInvertido;
    }

    public static void main(String[] args) {
        int[] numeros = {1, 2, 3, 4, 5};
        numeros = invertirArray(numeros);
        System.out.println(Arrays.toString(numeros));

    }

}
