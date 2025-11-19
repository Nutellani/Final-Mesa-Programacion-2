package finalprog2;

import java.util.Scanner;
import java.util.InputMismatchException;

public class FinalProg2 {

    private static Scanner sc = new Scanner(System.in).useDelimiter("\n");

    public static void main(String[] args) {

        Libreria libreria = new Libreria();
        Cliente anaLopez = new Cliente("Ana Lopez", "30303030");
        Libro libro1 = new Libro("1984", "9870452534946", 4500d, 10);
        libreria.agregarCliente(anaLopez);
        libreria.agregarLibro(libro1);
        anaLopez.agregarCompra(libro1);
        
        Integer option = 9;
        
        do {

            showMenu();
            System.out.print("Ingrese una opcion: ");

            try {
                option = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Tipo de dato ingresado no es el esperado...");
            }

            if (option != 0) {
                doSwitch(option);
            }

        } while (option != 0);

        System.out.println("\nSaliste del programa...");
    }

    // METHODS
    private static void showMenu() {
        System.out.println("\nQue desea hacer manin?"
                + "\n1: Registrar Libros"
                + "\n2: Registrar Clientes"
                + "\n3: Vender Libro a Cliente"
                + "\n4: Listar Libros comprados"
                + "\n5: Listar Compradores por Libro"
                + "\n6: Imprimir Clientes y sus compras (RECUSRIVIDAD)"
                + "\n0: SALIR\n");
    }

    private static void doSwitch(Integer option) {

        switch (option) {
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            default:
                System.out.println("No hiciste nada lel..\n");
        }
    }

}
