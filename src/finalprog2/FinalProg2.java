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
        libro1.decrementarStock();

        Integer option = 9;

        do {

            showMenu();
            System.out.print("Ingrese una opcion: ");

            try {
                option = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Tipo de dato ingresado no es el esperado...");
                sc.next(); // parece que al entrar en el catch la variable de tipo Scanner no borra su valor, como ve que ya "tiene valor" continua usando el valor ya ingresado y vuelve a provocar el InputMismatchException y provoca un bucle
            }

            if (option != 0) {
                doSwitch(option, libreria);
            }

        } while (option != 0);

        System.out.println("\nSaliste del programa...\n");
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

    private static void doSwitch(Integer option, Libreria libreria) {

        switch (option) {
            case 1:
                LibreriaService.agregarLibros(libreria);
                break;
            case 2:
                LibreriaService.agregarCliente(libreria);
                break;
            case 3:
                LibreriaService.venderLibro(libreria);
                break;
            case 4:
                LibreriaService.buscarLibroComprado(libreria);
                break;
            case 5:
                LibreriaService.buscarCompradoresPorLibro(libreria);
                break;
            case 6:
                int aux = 0;
                LibreriaService.listarClientesYSusCompras(libreria, aux);
                break;
            default:
                System.out.println("No hiciste nada lel..\n");
        }
    }

}
