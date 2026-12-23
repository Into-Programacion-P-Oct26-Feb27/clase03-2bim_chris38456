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
public class Ejemplo021 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Creación de arreglo bidimensionales
        String cadenaFinal = "";
        // forma 1
        int[][] arreglo1 = new int[3][4];
        
        // Asignación de valores en cada posición
        // Fila 0
        arreglo1[0][0] = 10;
        arreglo1[0][1] = 20;
        arreglo1[0][2] = 1000; // Valor que ya tenías
        arreglo1[0][3] = 40;
        
        arreglo1[1][0] = 50;
        arreglo1[1][1] = 60;
        arreglo1[1][2] = 70;
        arreglo1[1][3] = 80;
        
        arreglo1[2][0] = 90;
        arreglo1[2][1] = 100;
        arreglo1[2][2] = 110;
        arreglo1[2][3] = 120;
        
        // Recorrido para presentar los datos
        for (int fila = 0; fila < arreglo1.length; fila++) {
            for (int col = 0; col < arreglo1[fila].length; col++) {
                cadenaFinal = String.format("%sfila[%d] columna[%d] = %d\n",
                        cadenaFinal, fila, col, arreglo1[fila][col]);
            }
        }
        System.out.printf("%s\n", cadenaFinal);
    }
}

