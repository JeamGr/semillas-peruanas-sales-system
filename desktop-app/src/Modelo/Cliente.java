
package Modelo;


public class Cliente {
    private int id_cliente;
    private String nombreRazonSocial;
    private String dni;
    private String ruc;
    private String direccion;
    private String telefono;    

    public Cliente() {
    }

    public Cliente(int id_cliente, String nombreRazonSocial, String dni, String ruc, String direccion, String telefono) {
        this.id_cliente = id_cliente;
        this.nombreRazonSocial = nombreRazonSocial;
        this.dni = dni;
        this.ruc = ruc;
        this.direccion = direccion;
        this.telefono = telefono;
    }

    public int getId_cliente() {
        return id_cliente;
    }

    public void setId_cliente(int id_cliente) {
        this.id_cliente = id_cliente;
    }

    public String getNombreRazonSocial() {
        return nombreRazonSocial;
    }

    public void setNombreRazonSocial(String nombreRazonSocial) {
        this.nombreRazonSocial = nombreRazonSocial;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getRuc() {
        return ruc;
    }

    public void setRuc(String ruc) {
        this.ruc = ruc;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    @Override
    public String toString() {
        return getNombreRazonSocial(); 
    }
    
}
