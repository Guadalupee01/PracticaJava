import java.util.*;

public class PracticarEstructurasdeDatos {

    static void iniciar() {
        opciones();
    }

static Vector<Boolean> vecrepeticion =
        new Vector<>(Collections.nCopies(10, false));

static int aleatorio(int n) {
    int numero = (int)(Math.random() * n + 1);
    return evitarRepeticones(numero, n);
}

static int evitarRepeticones(int numero, int n) {
    if (vecrepeticion.get(numero - 1)) {
        return aleatorio(n); 
    }
    vecrepeticion.set(numero - 1, true);
    return numero;
}



    static void opciones() {
        int opcion = 0;
        System.out.println("Opciones de Estructuras de Datos o aleatorio");
        System.out.println("1. Vectores y matrices");
        System.out.println("2. Mapas");
        System.out.println("3. Colas, Pila y Lista");
        
        opcion = Principal.leer.nextInt();
        
        switch (opcion) {
            case 1:
                VectoresyMatrizes();
                break;
            case 2:
                Mapas();
                break;
            case 3:
                ColaPilayLista();
                break;
            default:
                System.out.println("Esa opcion no existe");
                opciones();
        }
    }

    static void VectoresyMatrizes() {
        System.out.println("¿Cuántas preguntas quieres?");
        int preguntas = Principal.leer.nextInt();

        if (preguntas > 5) {
            System.out.println("Solo tengo 5 variantes de vectores. Te haré 5 preguntas.");
            preguntas = 5;
        }

        Principal.leer.nextLine();
        String respuesta = "";

        while (preguntas-- > 0) {

            switch (aleatorio(5)) {
                // CASO 1: VECTOR DE INT
                case 1:
                    System.out.println("\nPREGUNTA: Escribe la línea para crear un vector de enteros llamado 'v' en C++.");
                    System.out.println("(Ejemplo de formato: vector<tipo> nombre;)");
                    respuesta = Principal.leer.nextLine();

                    if (respuesta.equals("vector<int> v;")) {
                        System.out.println("¡Correcto!");
                    } else {
                        System.out.println("Incorrecto. La respuesta exacta es: vector<int> v;");
                    }
                    break;

                // CASO 2: VECTOR DE CHAR
                case 2:
                    System.out.println("\nPREGUNTA: Escribe la línea para crear un vector de caracteres llamado 'v'.");
                    respuesta = Principal.leer.nextLine();

                    if (respuesta.equals("vector<char> v;")) {
                        System.out.println("¡Correcto!");
                    } else {
                        System.out.println("Incorrecto. La respuesta exacta es: vector<char> v;");
                    }
                    break;

                // CASO 3: VECTOR DE STRING
                case 3:
                    System.out.println("\nPREGUNTA: Escribe la línea para crear un vector de textos (strings) llamado 'v'.");
                    respuesta = Principal.leer.nextLine();

                    if (respuesta.equals("vector<string> v;")) {
                        System.out.println("¡Correcto!");
                    } else {
                        System.out.println("Incorrecto. La respuesta exacta es: vector<string> v;");
                    }
                    break;

                // CASO 4: MATRIZ (VECTOR DE VECTORES)
                case 4:
                    System.out.println("\nPREGUNTA: ¿Cómo declaras una Matriz (vector de vectores) de enteros llamada 'matriz'?");
                    respuesta = Principal.leer.nextLine();

                    if (respuesta.equals("vector<vector<int>> matriz;") || respuesta.equals("vector<vector<int> > matriz;")) {
                        System.out.println("¡Correcto!");
                    } else {
                        System.out.println("Incorrecto. La respuesta es: vector<vector<int>> matriz;");
                    }
                    break;

                // CASO 5: MATRIZ INICIALIZADA EN 0
                case 5:
                    System.out.println("\nPREGUNTA: Crea una matriz de 3x3 enteros llamada 'matriz' e iníciala toda en 0.");
                    System.out.println("Pista: vector<vector<int>> nombre(filas, vector<int>(columnas, valor));");
                    respuesta = Principal.leer.nextLine();

                    if (respuesta.equals("vector<vector<int>> matriz(3, vector<int>(3, 0));")) {
                        System.out.println("¡Correcto!");
                    } else {
                        System.out.println("Incorrecto. Es: vector<vector<int>> matriz(3, vector<int>(3, 0));");
                    }
                    break;
            }
        }
    }

    static void Mapas() {
        System.out.println("¿Cuántas preguntas quieres?");
        int preguntas = Principal.leer.nextInt();

        // Ajustamos el límite a 4 variantes de mapas
        if (preguntas > 4) {
            System.out.println("Solo tengo 4 variantes de mapas. Te haré 4 preguntas.");
            preguntas = 4;
        }

        Principal.leer.nextLine(); // Limpieza de buffer
        String respuesta = "";

        while (preguntas-- > 0) {

            switch (aleatorio(4)) {

                // CASO 1: MAPA BÁSICO (String -> Int)
                case 1:
                    System.out.println("\nPREGUNTA: Declara un mapa llamado 'edades' donde la clave sea un nombre (string) y el valor la edad (int).");
                    respuesta = Principal.leer.nextLine();

                    if (respuesta.equals("map<string, int> edades;")) {
                        System.out.println("¡Correcto!");
                    } else {
                        System.out.println("Incorrecto. La respuesta es: map<string, int> edades;");
                    }
                    break;

                // CASO 2: MAPA INVERSO (Int -> String)
                case 2:
                    System.out.println("\nPREGUNTA: Declara un mapa llamado 'matriculas' donde la clave sea el ID (int) y el valor el nombre (string).");
                    respuesta = Principal.leer.nextLine();

                    if (respuesta.equals("map<int, string> matriculas;")) {
                        System.out.println("¡Correcto!");
                    } else {
                        System.out.println("Incorrecto. La respuesta es: map<int, string> matriculas;");
                    }
                    break;

                // CASO 3: String -> Dirección de memoria de LISTA
                case 3:
                    System.out.println("\nPREGUNTA DIFÍCIL: Declara un mapa llamado 'directorio'.");
                    System.out.println("La clave es un nombre (string) y el valor es la DIRECCIÓN DE MEMORIA (puntero) de una lista de enteros.");
                    System.out.println("Pista: Usa el asterisco * para indicar puntero.");
                    respuesta = Principal.leer.nextLine();

                    if (respuesta.equals("map<string, list<int>*> directorio;")) {
                        System.out.println("¡Correcto! Guardarás punteros a listas.");
                    } else {
                        System.out.println("Incorrecto. La sintaxis es: map<string, list<int>*> directorio;");
                    }
                    break;

                // CASO 4: String -> Dirección de memoria de COLA
                case 4:
                    System.out.println("\nPREGUNTA DIFÍCIL: Declara un mapa llamado 'banco'.");
                    System.out.println("La clave es una caja (string) y el valor es la DIRECCIÓN DE MEMORIA (puntero) de una cola de clientes (int).");
                    respuesta = Principal.leer.nextLine();

                    if (respuesta.equals("map<string, queue<int>*> banco;")) {
                        System.out.println("¡Correcto! Guardarás punteros a colas.");
                    } else {
                        System.out.println("Incorrecto. La sintaxis es: map<string, queue<int>*> banco;");
                    }
                    break;
            }
        }
    }

    static void ColaPilayLista() {
        System.out.println("¿Cuántas preguntas quieres?");
        int preguntas = Principal.leer.nextInt();

        if (preguntas > 6) {
            System.out.println("Solo tengo 6 variantes. Te haré 6 preguntas.");
            preguntas = 6;
        }

        Principal.leer.nextLine(); // Limpieza de buffer
        String respuesta = "";

        while (preguntas-- > 0) {

            switch (aleatorio(6)) {
                // --- COLAS (QUEUE) ---
                case 1:
                    System.out.println("\nPREGUNTA: Declara una Cola (Queue) de enteros llamada 'cola'.");
                    respuesta = Principal.leer.nextLine();

                    if (respuesta.equals("queue<int> cola;")) {
                        System.out.println("¡Correcto!");
                    } else {
                        System.out.println("Incorrecto. La respuesta es: queue<int> cola;");
                    }
                    break;

                case 2:
                    System.out.println("\nPREGUNTA: Declara una Cola de textos (strings) llamada 'clientes'.");
                    respuesta = Principal.leer.nextLine();

                    if (respuesta.equals("queue<string> clientes;")) {
                        System.out.println("¡Correcto!");
                    } else {
                        System.out.println("Incorrecto. La respuesta es: queue<string> clientes;");
                    }
                    break;

                // --- PILAS (STACK) ---
                case 3:
                    System.out.println("\nPREGUNTA: Declara una Pila (Stack) de enteros llamada 'pila'.");
                    respuesta = Principal.leer.nextLine();

                    if (respuesta.equals("stack<int> pila;")) {
                        System.out.println("¡Correcto!");
                    } else {
                        System.out.println("Incorrecto. La respuesta es: stack<int> pila;");
                    }
                    break;

                case 4:
                    System.out.println("\nPREGUNTA: Declara una Pila de decimales (double) llamada 'precios'.");
                    respuesta = Principal.leer.nextLine();

                    if (respuesta.equals("stack<double> precios;")) {
                        System.out.println("¡Correcto!");
                    } else {
                        System.out.println("Incorrecto. La respuesta es: stack<double> precios;");
                    }
                    break;

                // --- LISTAS (LIST) ---
                case 5:
                    System.out.println("\nPREGUNTA: Declara una Lista (List) de enteros llamada 'lista'.");
                    respuesta = Principal.leer.nextLine();

                    if (respuesta.equals("list<int> lista;")) {
                        System.out.println("¡Correcto!");
                    } else {
                        System.out.println("Incorrecto. La respuesta es: list<int> lista;");
                    }
                    break;

                case 6:
                    System.out.println("\nPREGUNTA: Declara una Lista de caracteres (char) llamada 'letras'.");
                    respuesta = Principal.leer.nextLine();

                    if (respuesta.equals("list<char> letras;")) {
                        System.out.println("¡Correcto!");
                    } else {
                        System.out.println("Incorrecto. La respuesta es: list<char> letras;");
                    }
                    break;
            }
        }
    }

}