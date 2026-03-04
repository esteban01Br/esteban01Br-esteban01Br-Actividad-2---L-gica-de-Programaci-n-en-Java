package com.example;

public class Operadores {

    public static void demostrarAritmeticos() {
        int a = 10, b = 3;

        System.out.println("Suma: " + (a + b));
        System.out.println("Resta: " + (a - b));
        System.out.println("Multiplicación: " + (a * b));
        System.out.println("División: " + (a / b));
        System.out.println("Módulo: " + (a % b));
    }

    public static void demostrarIncrementoDecremento() {
        int x = 5;
        System.out.println("Prefijo: " + (++x));
        System.out.println("Sufijo: " + (x--));
    }

    public static void demostrarRelacionales() {
        int a = 5, b = 10;
        System.out.println(a > b);
        System.out.println(a <= b);
    }

    public static void demostrarLogicos() {
        boolean a = true, b = false;
        System.out.println(a && b);
        System.out.println(a || b);
        System.out.println(!a);
    }

    public static void demostrarAsignacionCompuesta() {
        int x = 5;
        x += 3;
        System.out.println("Asignación compuesta: " + x);
    }

    public static void demostrarOperadorTernario() {
        int edad = 18;
        String mensaje = (edad >= 18) ? "Mayor" : "Menor";
        System.out.println(mensaje);
    }
}