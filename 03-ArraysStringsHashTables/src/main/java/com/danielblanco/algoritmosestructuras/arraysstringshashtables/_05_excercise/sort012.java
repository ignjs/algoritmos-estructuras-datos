package com.danielblanco.algoritmosestructuras.arraysstringshashtables._05_excercise;

/* 
 * Dado un arreglo de 0s, 1s y 2s, ordena el arreglo de forma que todos los 0s estén al principio,
 * luego todos los 1s y finalmente todos los 2s.
 */
public class sort012 {
    public void sorts012(int[] arr) {
        int low = 0;
        int mid = 0;
        int high = arr.length - 1;

        while (mid <= high) {
            switch (arr[mid]) {
                case 0:
                    // Si es 0, lo movemos al frente (zona low)
                    swap(arr, low, mid);
                    low++;
                    mid++;
                    break;
                case 1:
                    // Si es 1, ya está en la zona media, solo avanzamos
                    mid++;
                    break;
                case 2:
                    // Si es 2, lo mandamos al final (zona high)
                    swap(arr, mid, high);
                    // No incrementamos mid porque el valor que vino de high
                    // aún no ha sido evaluado.
                    high--;
                    break;
            }
        }

    }

    // Método auxiliar para intercambiar elementos
    private void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}

/*
 * Imagina que tienes una fila de pelotas de tres colores: Rojo (0), Blanco (1)
 * y Azul (2), pero están todas mezcladas. Tienes tres zonas en el suelo: la
 * zona izquierda para las rojas, el centro para las blancas y la derecha para
 * las azules.
 * 
 * Pones un dedo al inicio de la fila (puntero bajo) y otro dedo recorriendo la
 * fila (puntero medio). También pones un dedo al final de la fila (puntero
 * alto).
 * 
 * Miras la pelota donde está tu dedo medio:
 * 
 * ¿Es Roja (0)? La pateas hacia el dedo bajo y mueves ambos dedos hacia la
 * derecha.
 * 
 * ¿Es Blanca (1)? No haces nada, está en su zona (el medio). Solo mueves el
 * dedo medio hacia la derecha.
 * 
 * ¿Es Azul (2)? La pateas hacia donde está el dedo alto. Como no sabes qué
 * color era la pelota que estaba allá al fondo, dejas el dedo medio quieto para
 * revisarla en el siguiente turno, y solo mueves el dedo alto hacia la
 * izquierda.
 */