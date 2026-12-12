
package Modelo;


public class DetalleVenta {
    private int idDetalle;
    private int idVenta;
    private int idProducto;
    private int idPresentacion;
    private int cantidad;
    private double precioUnitario;
    private double SubTotal;

    public DetalleVenta() {
    }

    
    public DetalleVenta(int idDetalle, int idVenta, int idProducto, int idPresentacion, int cantidad, double precioUnitario, double SubTotal) {
        this.idDetalle = idDetalle;
        this.idVenta = idVenta;
        this.idProducto = idProducto;
        this.idPresentacion = idPresentacion;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.SubTotal = SubTotal;
    }

    public int getIdDetalle() {
        return idDetalle;
    }

    public void setIdDetalle(int idDetalle) {
        this.idDetalle = idDetalle;
    }

    public int getIdVenta() {
        return idVenta;
    }

    public void setIdVenta(int idVenta) {
        this.idVenta = idVenta;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public int getIdPresentacion() {
        return idPresentacion;
    }

    public void setIdPresentacion(int idPresentacion) {
        this.idPresentacion = idPresentacion;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public double getSubTotal() {
        return SubTotal;
    }

    public void setSubTotal(double SubTotal) {
        this.SubTotal = SubTotal;
    }
    
    
}
