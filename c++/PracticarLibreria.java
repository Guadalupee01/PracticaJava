import java.util.Collections;
import java.util.Vector;

public class PracticarLibreria {
static Vector<Boolean> vecrepeticion = new Vector<>(Collections.nCopies(16, false));

    public static void iniciar() {
        System.out.println("Practicar Librerias");
        opciones();

    }

    static int aleatorio() {
        int numero = 0;
        numero = (int) (Math.random() * 11 + 1);
        evitarRepeticones(numero);
        return numero;  
    }

    static void evitarRepeticones(int numero){
        if(vecrepeticion.get(numero -1) == true){
            aleatorio();
            return;
        }
        vecrepeticion.set(numero -1, true);
    }

    static void opciones() {
        int opcion = 0;
        System.out.println("Opciones de Librerias o aleatorio");
        System.out.println("1. Aleatorio");
        opcion = Principal.leer.nextInt();
        switch (opcion) {
            case 1:
                preguntas();
                break;
            default:
                System.out.println("Esa opcion no existe");
                opciones();
        }

    }

    static void preguntas() {

        System.out.println("Cuantas preguntas quieres?");
        int preguntas = Principal.leer.nextInt();
        if(preguntas >11){
            System.out.println("Solo hay 11 preguntas disponibles. Se te haran 11 preguntas.");
            preguntas();
            return;
        }
        Principal.leer.nextLine();
        String respuesta = "";
        while (preguntas-- > 0) {
            switch (aleatorio()) {

                // --- BLOQUE DE COLAS (QUEUE) ---
                case 1:
                    System.out.println("\nPREGUNTA: Para usar una Cola (Queue) en C++, ¿qué librería ocupo?");
                    respuesta = Principal.leer.nextLine();

                    if (respuesta.equals("#include <queue>")) {
                        System.out.println("¡Correcto!");
                    } else {
                        System.out.println("Incorrecto. La respuesta correcta es: #include <queue>");

                    }
                    break;

                case 2:
                    System.out.println(
                            "\nPREGUNTA: Para usar una Lista Doblemente Enlazada (List) en C++, ¿qué librería ocupo?");
                    respuesta = Principal.leer.nextLine();
                    if (respuesta.equals("#include <list>")) {
                        System.out.println("¡Correcto!");
                    } else {
                        System.out.println("Incorrecto. La respuesta correcta es: #include <list>");

                    }
                    break;

                case 3:
                    System.out.println("\nPREGUNTA: Para usar un Vector (Arreglo dinámico) en C++, ¿qué librería ocupo?");
                    respuesta = Principal.leer.nextLine();
                    if (respuesta.equals("#include <vector>")) {
                        System.out.println("¡Correcto!");
                    } else {
                        System.out.println("Incorrecto. La respuesta correcta es: #include <vector>");
                    }
                    break;

                case 4:
                    System.out.println("\nPREGUNTA: Para usar una Pila (Stack - LIFO) en C++, ¿qué librería ocupo?");
                    respuesta = Principal.leer.nextLine();
                    if (respuesta.equals("#include <stack>")) {
                        System.out.println("¡Correcto!");
                    } else {
                        System.out.println("Incorrecto. La respuesta correcta es: #include <stack>");
                    }
                    break;

                 case 6:
                System.out.println(
                        "\nPREGUNTA: Para usar una Pila (Stack - LIFO) en C++, ¿qué librería ocupo?");
                respuesta = Principal.leer.nextLine();
                if (respuesta.equals("#include <stack>")) {
                    System.out.println("¡Correcto!");
                } else {
                    System.out.println("Incorrecto. La respuesta correcta es: #include <stack>");
                }
                break;

            

                case 7:
                    System.out.println(
                            "\nPREGUNTA: Para usar una 'Double Ended Queue' (Cola de doble extremo) en C++, ¿qué librería ocupo?");
                    respuesta = Principal.leer.nextLine();
                    if (respuesta.equals("#include <deque>")) {
                        System.out.println("¡Correcto!");
                    } else {
                        System.out.println("Incorrecto. La respuesta correcta es: #include <deque>");
                    }
                    break;

                // --- TEXTO Y ENTRADA/SALIDA ---
                case 8:
                    System.out.println("\nPREGUNTA: Para usar 'string' (cadenas de texto) en C++, ¿qué librería ocupo?");
                    respuesta = Principal.leer.nextLine();
                    if (respuesta.equals("#include <string>")) {
                        System.out.println("¡Correcto!");
                    } else {
                        System.out.println("Incorrecto. La respuesta correcta es: #include <string>");
                    }
                    break;

                case 9:
                    System.out.println(
                            "\nPREGUNTA: Para usar 'cout' y 'cin' (imprimir y leer) en C++, ¿qué librería ocupo?");
                    respuesta = Principal.leer.nextLine();
                    if (respuesta.equals("#include <iostream>")) {
                        System.out.println("¡Correcto!");
                    } else {
                        System.out.println("Incorrecto. La respuesta correcta es: #include <iostream>");
                    }
                    break;



                // --- UTILIDADES ---
                case 10:
                    System.out.println(
                            "\nPREGUNTA: Para usar funciones matemáticas como 'pow', 'sqrt', 'sin' en C++, ¿qué librería ocupo?");
                    respuesta = Principal.leer.nextLine();
                    if (respuesta.equals("#include <cmath>")) {
                        System.out.println("¡Correcto!");
                    } else {
                        System.out.println("Incorrecto. La respuesta correcta es: #include <cmath>");
                    }
                    break;

                case 11:
                    System.out.println(
                            "\nPREGUNTA: Para usar 'sort' (ordenar), 'reverse' o 'binary_search' en C++, ¿qué librería ocupo?");
                    respuesta = Principal.leer.nextLine();
                    if (respuesta.equals("#include <algorithm>")) {
                        System.out.println("¡Correcto!");
                    } else {
                        System.out.println("Incorrecto. La respuesta correcta es: #include <algorithm>");
                    }
                    break;

            }

        }

    }

}