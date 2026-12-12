
package Modelo;


public class Producto {
    private int id_producto;
    private String nombre;
    private String nombre_presentacion;
    private int id_presentacion;
    private double precio_unitario;
    private int stock;

    public Producto() {
    }

    
    public Producto(int id_producto, String nombre, String nombre_presentacion, int id_presentacion, double precio_unitario, int stock) {
        this.id_producto = id_producto;
        this.nombre = nombre;
        this.nombre_presentacion = nombre_presentacion;
        this.id_presentacion = id_presentacion;
        this.precio_unitario = precio_unitario;
        this.stock = stock;
    }

    public int getId_producto() {
        return id_producto;
    }

    public void setId_producto(int id_producto) {
        this.id_producto = id_producto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre_presentacion() {
        return nombre_presentacion;
    }

    public void setNombre_presentacion(String nombre_presentacion) {
        this.nombre_presentacion = nombre_presentacion;
    }

    public int getId_presentacion() {
        return id_presentacion;
    }

    public void setId_presentacion(int id_presentacion) {
        this.id_presentacion = id_presentacion;
    }

    public double getPrecio_unitario() {
        return precio_unitario;
    }

    public void setPrecio_unitario(double precio_unitario) {
        this.precio_unitario = precio_unitario;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

}
