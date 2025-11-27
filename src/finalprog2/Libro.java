package finalprog2;

public class Libro {

    private String titulo;
    private String codigoISBN;
    private Double precio;
    private Integer stock;

    public Libro() {
        
    }

    public Libro(String titulo, String codigoISBN, Double precio, Integer stock) {
        this.titulo = titulo;
        this.codigoISBN = codigoISBN;
        this.precio = precio;
        this.stock = stock;
    }

    // GETTERS & SETTERS
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getCodigoISBN() {
        return codigoISBN;
    }

    public void setCodigoISBN(String codigoISBN) {
        this.codigoISBN = codigoISBN;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    // METHODS
    public Boolean contieneStock(){
        return this.stock > 0;
    }
    
    public void decrementarStock(){
        this.stock--;
    }
}
