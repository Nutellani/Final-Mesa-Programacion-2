package finalprog2;

import java.util.ArrayList;
import java.util.Scanner;

public class LibreriaService {

    private static Scanner sc = new Scanner(System.in).useDelimiter("\n");

    // METHODS
    public static void agregarLibros(Libreria libreria) {

        System.out.print("\nIngrese el titulo del Libro: ");
        String titulo = sc.next();

        System.out.print("Ingrese el codigo ISBN: ");
        String codigoISBN = sc.next();

        System.out.print("Ingrese el precio: ");
        Double precio = sc.nextDouble();

        System.out.print("Ingrese el Stock: ");
        Integer stock = sc.nextInt();

        Libro libro = new Libro(titulo, codigoISBN, precio, stock);
        libreria.agregarLibro(libro);
    }

    public static void agregarCliente(Libreria libreria) {

        System.out.print("Ingrese Nombre del Cliente: ");
        String nombre = sc.next();

        System.out.print("Ingrese su DNI: ");
        String DNI = sc.next();

        Cliente cliente = new Cliente(nombre, DNI);
        libreria.agregarCliente(cliente);
    }

    public static void venderLibro(Libreria libreria) {

        Libro libro = buscarLibro(libreria.getListaLibros());
        if (libro == null) {
            return;
        }
        
        if (libro.contieneStock()) {
            System.out.println("Libro sin STOCK");
            return;
        }

        Cliente cliente = buscarCliente(libreria.getListaClientes()); // al ser el MISMO objeto se ahorra crear otra instancia (direccion de memoria) es decir que no hace falta buscarlo en libreria.listaClientes, son exactamente el mismo objeto :)
        if (cliente == null) {
            System.out.println("Cliente no encontrado");
            return;
        }

        cliente.agregarCompra(libro);
        libro.decrementarStock();
    }

    private static Libro buscarLibro(ArrayList<Libro> libros) {

        System.out.print("\nQue Libro desea buscar: ");
        String tituloABuscar = sc.next();

        for (Libro libro : libros) {
            if (libro.getTitulo().equals(tituloABuscar)) {
                return libro;
            }
        }
        System.out.println("El librillo no se ha encontradirijillo...");
        return null;
    }

    private static Cliente buscarCliente(ArrayList<Cliente> clientes) {

        String nombreABuscar = sc.next();

        for (Cliente cliente : clientes) {
            if (cliente.getNombre().equals(nombreABuscar)) {
                return cliente;
            }
        }

        System.out.println("Cliente no encontrado...");
        return null;
    }

//    public static void mostrarLibros(Libreria libreria) {
//        if (libreria.getListaLibros().isEmpty()) {
//            return;
//        }
//        mostrarListaLibros(libreria.getListaLibros(), 0);
//    }
//    
//    private static void mostrarListaLibros(ArrayList<Libro> libros, int index) {
//        if (index == libros.size()) {
//            return;
//        }
//        
//        System.out.println(libros.get(index));
//        mostrarListaLibros(libros, ++index);
//    }
}
