package ejercicio_resuelto;

public class Venta {

    private int idArticulo;
    private int cantidad;
    private double precioUnitario;

    public Venta(int idArticulo, int cantidad, double precioUnitario) {
        this.idArticulo = idArticulo;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    public int getIdArticulo() {
        return idArticulo;
    }

    public void setIdArticulo(int idArticulo) {
        this.idArticulo = idArticulo;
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

    public double totalVenta(){
        return precioUnitario * cantidad;
    }
}
