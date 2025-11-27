/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.numeroterminaen4;

/**
 *
 * @author Raul Espinal Fermin
 */
import java.util.Scanner;
public class NumeroTerminaEn4 {
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

        System.out.print("Digite un número entero: ");
        int num = sc.nextInt();

        int ultimo = num % 10;

        if (ultimo == 4) {
            System.out.println("El número termina en 4.");
        } else {
            System.out.println("El número no termina en 4.");
        }
    }
}
        