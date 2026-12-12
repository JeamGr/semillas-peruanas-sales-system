package Logica;

import Modelo.DetalleVenta;
import Modelo.Producto;
import Datos.GestorBDProducto;
import Datos.GestorBDVenta;
import Modelo.Cliente;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.swing.table.DefaultTableModel;
public class ControladorVenta {
    GestorBDVenta gestorVenta = new GestorBDVenta();
    GestorBDProducto gestorProducto= new GestorBDProducto();
    //VALIDACIONES
    public boolean validarClienteSeleccionado(String nombreCliente) {
        return !"---Seleccionar---".equals(nombreCliente);
    }

    public boolean validarProductoSeleccionado(String nombreProducto) {

        return !"---Seleccionar---".equals(nombreProducto);
    }

    public boolean validarCantidadRegistrada(DefaultTableModel modeloRegistroVenta) {
        return modeloRegistroVenta.getRowCount() != 0;
    }

    public int validarCantidadTexto(String cantidadTexto) {
        int cantidad;
        try {
            cantidad = Integer.parseInt(cantidadTexto);
            return (cantidad > 0) ? cantidad : -1;
        } catch (NumberFormatException e) {
            e.printStackTrace();
            return -1;
        }
    }

    public boolean sinStock(Producto producto) {
        return producto.getStock() == 0;
    }

    public boolean stockInsuficiente(Producto producto, int cantidad) {
        return producto.getStock() < cantidad;
    }

    public boolean productoYaAgregadoATabla(Producto productoActual, DefaultTableModel modelo) {
        for (int i = 0; i < modelo.getRowCount(); i++) {
            if (productoActual.getId_producto() == Integer.parseInt(modelo.getValueAt(i, 1).toString())
                    && productoActual.getId_presentacion() == Integer.parseInt(modelo.getValueAt(i, 2).toString())) {
                return true;
            }
        }
        return false;
    }
    public void reponerStockAnterior(int idVenta) {
        List<DetalleVenta> detallesAnteriores = gestorVenta.obtenerDetalleVentaPorIdVenta(idVenta);
        for (DetalleVenta anterior : detallesAnteriores) {
            gestorProducto.reponerStock(anterior.getIdProducto(), anterior.getCantidad());
        }
    }
    //CREAR OBJETOS
    public Object[] crearRegistroVenta(Producto producto, int cantidad, double subtotal) {
        Object[] fila = {
            null,
            producto.getId_producto(),
            producto.getId_presentacion(),
            producto.getNombre(),
            producto.getNombre_presentacion(),
            cantidad,
            producto.getPrecio_unitario(),
            subtotal
        };
        return fila;
    }
    
}
