package finalprog2;

import java.util.ArrayList;

public class Cliente {

    private String nombre;
    private String DNI;
    private ArrayList<Libro> historialCompras = new ArrayList<>();

    public Cliente() {
    }

    public Cliente(String nombre, String DNI) {
        this.nombre = nombre;
        this.DNI = DNI;
    }
    
    public Cliente(String nombre, String DNI, ArrayList<Libro> listaLibros) {
        this.nombre = nombre;
        this.DNI = DNI;
        this.historialCompras = listaLibros;
    }

    // GETTERS & SETTERS
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDNI() {
        return DNI;
    }

    public void setDNI(String DNI) {
        this.DNI = DNI;
    }

    public ArrayList<Libro> getListaLibros() {
        return historialCompras;
    }

    public void setListaLibros(ArrayList<Libro> listaLibros) {
        this.historialCompras = listaLibros;
    }

    // METHODS
    public void agregarCompra(Libro libro){
        this.historialCompras.add(libro);
    }
    
    
}
