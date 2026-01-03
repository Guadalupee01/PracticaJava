import java.util.Scanner;
public class Principal {
     static Scanner leer  = new Scanner(System.in);    

    public static void main(String[] args) {
        System.out.println("Bienvenido :D");
        cosas(opciones());

    }


static public int opciones() { 
    int opcion = 0;
    System.out.println("Elige una opcion: ");
    System.out.println("1. Practicar Librerias");
    System.out.println("2. Ptracticar Estructuras de Datos");
    opcion = leer.nextInt();

    return opcion;
}

static public void cosas(int variable) {
    switch (variable) {

    case 1: 
        PracticarLibreria.iniciar();
    break;
    case 2:
        PracticarEstructurasdeDatos.iniciar();
    break;
    default:    
        System.out.println("Cosa por defecto");

    }



}















}


