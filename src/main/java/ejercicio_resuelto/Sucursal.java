package ejercicio_resuelto;

import java.util.ArrayList;

public class Sucursal {
    private int id;
    private String nombre;
    private Articulo[] articulos;
    // es un array dinámico porque no sé cuantas ventas voy a hacer
    private ArrayList<Venta> ventas;

    public Sucursal(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        // El número máximod de articulos está definido en Ejercicio resuelto, se accede directamente
        // por la variable static
        this.articulos = new Articulo[EjercicioResuelto.NUM_ARTICULOS];
        this.ventas = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void addArticulo(Articulo articulo){
        // copio los valores para no pasarlo por referencia
        Articulo copyArticulo = new Articulo(articulo.getId(),articulo.getName(),articulo.getPrecio());
        // esto lo dejo así porque el algoritmo se puede mejorar:
        //  si existe el ID en la lista de articulos sde sucursal, se puede incrementar la cantidad del mismo,
        //  pero esto no lo estamos teniendo en cuenta. Es decir, no estoy teniendo en cuenta la cantidad de artículo
        //  que se añade al almacén. ¿Cómo hacerlo? Se podría crear otro objeto `ArticuloSucursal` donde aparte de los datos
        //  del articulo tuviera la cantidad. Esto se puede resolver, por ejemplo, con Herencia
        this.articulos[0] = copyArticulo;
    }

    public Articulo[] getArticulos(){ return this.articulos; }

    public void addVenta(Articulo articulo, int cantidad){
        ventas.add(new Venta(articulo.getId(),cantidad,articulo.getPrecio()));
    }

    public double totalVentas(){
        double dineroVentas = 0;
        for (int i = 0; i < this.ventas.size();i++){
            // se obtiene la venta del array
            Venta venta = this.ventas.get(i);
            dineroVentas += venta.totalVenta();
        }
        return dineroVentas;
    }

    @Override
    public String toString() {
        return "Sucursal{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}
