/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete01;

/**
 *
 * @author reroes
 */
public class Ejemplo062 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Creación de arreglo bidimensionales
        
        int[][] arreglo1 = {{10, 41, 40}, {1, 2, 3}};
        /*
        10      41      40
        1       2       3
        */
        int suma = 0;
        int valor;
        int SumaIndices = 0;
        
        for (int fila = 0; fila < arreglo1.length; fila++) {
            for (int col = 0; col < arreglo1[fila].length; col++) {
                valor = arreglo1[fila][col];
                SumaIndices = fila + col;
                
                // Condición: ambos índices pares y mayores a 0
                if (SumaIndices % 2 == 0 && SumaIndices > 0) {
                    suma = suma + valor;
                }
                // Estoy dando una condición que si es mayor a 0 y es par sumar.
            }
        }
        System.out.printf("Suma de valores del arreglo: %d\n", suma);
    }
    
}

