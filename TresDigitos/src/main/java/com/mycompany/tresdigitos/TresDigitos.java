/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tresdigitos;

/**
 *
 * @author Raul Espinal Fermin
 */
import java.util.Scanner;
public class TresDigitos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite un número entero: ");
        int num = sc.nextInt();

        int valor = Math.abs(num);

        if (valor >= 100 && valor <= 999) {
            System.out.println("El número tiene 3 dígitos.");
        } else {
            System.out.println("El número no tiene 3 dígitos.");
        }
    }
}
    

