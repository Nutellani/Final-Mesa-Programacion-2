package finalprog2;

import java.util.ArrayList;

public class Libreria {

    private ArrayList<Libro> listaLibros = new ArrayList<>();
    private ArrayList<Cliente> listaClientes = new ArrayList<>(); //

    public Libreria() {
    }

    public Libreria(ArrayList<Libro> listaLibros, ArrayList<Cliente> listaClientes) {
        this.listaLibros = listaLibros;
        this.listaClientes = listaClientes;
    }

    // GETTERS & SETTERS
    public ArrayList<Libro> getListaLibros() {
        return listaLibros;
    }

    public void setListaLibros(ArrayList<Libro> listaLibros) {
        this.listaLibros = listaLibros;
    }

    public ArrayList<Cliente> getListaClientes() {
        return listaClientes;
    }

    public void setListaClientes(ArrayList<Cliente> listaClientes) {
        this.listaClientes = listaClientes;
    }

    // METHODS
    public void agregarCliente(Cliente cliente) {
        this.listaClientes.add(cliente);
    }

    public void agregarLibro(Libro libro){
        this.listaLibros.add(libro);
    }
}
