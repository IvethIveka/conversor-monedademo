package com.conversor;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner lectura = new Scanner(System.in);

        System.out.println("*************************************");
        System.out.println("Sea bienvenido al Conversor de Moneda");
        System.out.println("*************************************");

        System.out.println("1) Dólar → Peso colombiano");
        System.out.println("2) Peso colombiano → Dólar");
        System.out.println("3) Salir");

        System.out.print("Elija una opción válida: ");

        int opcion = lectura.nextInt();

        if(opcion == 1){
            System.out.print("Ingrese el valor en dólares: ");
            double dolares = lectura.nextDouble();
            double resultado = dolares * 4000;
            System.out.println("Valor en pesos: " + resultado);
        }

        if(opcion == 2){
            System.out.print("Ingrese el valor en pesos: ");
            double pesos = lectura.nextDouble();
            double resultado = pesos / 4000;
            System.out.println("Valor en dólares: " + resultado);
        }

        if(opcion == 3){
            System.out.println("Programa finalizado");
        }
    }
}