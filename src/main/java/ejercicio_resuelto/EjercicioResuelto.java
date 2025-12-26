package ejercicio_resuelto;
//Crear un programa que lea los precios de 5 artículos y las cantidades vendidas por una
//empresa en sus 4 sucursales. Informar:
//Las cantidades totales de cada articulo.
//La cantidad de artículos en la sucursal 2.
//La cantidad del articulo 3 en la sucursal 1.
//La recaudación total de cada sucursal.
//La recaudación total de la empresa.
//La sucursal de mayor recaudación.

/**
 *
 * Mejoras:
 *
 * - Cambiar los articulos de la clase Sucursal a un array dinámico
 * - Registrar el número de artículos de un tipo disponibles en una sucursal
 *      se puede hacer de varias formas, pensar una de ellas.
 * - Mejorar el método addArticulo de la clase Sucursal para que, si en el array dinámico
 *   ya existe ese articulo, añadir la cantidad (n) a los artículos ya existentes.
 *
 *   - Mejorar el método addVenta para que se disminuya el número de artículos disponibles en dicha sucursal
 *     En el caso de que el número de artículos de ese tipo disponibles sea menor que el solicitado por la venta,
 *     devolver un error customizado.
 *
 *  - Implementar el Modelo Vista Controlador
 */
public class EjercicioResuelto {

     static final int NUM_ARTICULOS = 5;
     static final int NUM_SUCURSALES = 4;


     static Sucursal[] sucursales = new Sucursal[NUM_SUCURSALES];
     static Articulo[] articulos = new Articulo[NUM_ARTICULOS];

    public static void main(String[] args) {

        // este ejercicio viene muy bien para aprender el patrón MVC -no se está aplicando aquí-



        // rellenamos articulos. Los articulos se llamaran articulo 1, articulo 2, etc

        for(int i = 0; i < NUM_ARTICULOS;i++){
            String nombreArticulo = "Articulo " + (i + 1);
            // precio inventado y que evidentemente en cada iteración aumentará por culpa de la i
            double precio = (i + 1) * 4d;
            articulos[i]  = new Articulo(i, nombreArticulo, precio);
        }

        var nombreSucursales = new String[] {"Martos", "Jamilena", "Jaén", "Madrid"};
        for (int i = 0; i < NUM_SUCURSALES; i++){
            sucursales[i] = new Sucursal(i + 1, nombreSucursales[i]);
            // el almacen 1 tendrá el artuclo 1. El almacen 2 tendrá el articulo 2.
            // si se quiere cambiar el comportamiento primero habría que cambiar el método addArticulo
            // y añadir los articulos fuera de este bucle.
            sucursales[i].addArticulo(articulos[i]);
        }

        // CANTIDAD DE ARTICULOS EN SUCURSAL 2 -Cuidado estamos usando aquí array estaticos-.
        int cantidadArtSucursal2 = 0;
        for (Articulo a: sucursales[1].getArticulos()){
            if (a != null) cantidadArtSucursal2++;
        }
        System.out.println("Sucursal 2 numero de articulos: " + cantidadArtSucursal2);

        // La cantidad del articulo 3 en la sucursal 1

        int cantidadArt3Sucursal1 = 0;
        for (Articulo a: sucursales[0].getArticulos()){
            // TODO: este está mal a propósito
            if (a != null) cantidadArt3Sucursal1++;
            System.out.println("Sucursal 1 numero de articulos: " + cantidadArtSucursal2);

        }

        double total = 0;
        for (Sucursal s : sucursales){
            double ventas = s.totalVentas();
            total += ventas;
            System.out.println("Ventas totales en sucursal " + s.getNombre() + "=  " + ventas);
        }

        System.out.println("Ganancia total: " + total);
        //AÑADIMOS UNA VENTA
        sucursales[2].addVenta(articulos[2],2);
        Sucursal sucursalMayorRecaudacion = null;
        for (Sucursal s : sucursales){
            double ventas = s.totalVentas();
            if (sucursalMayorRecaudacion ==  null || sucursalMayorRecaudacion.totalVentas() < ventas){
                sucursalMayorRecaudacion = s;
            }
        }
        System.out.println("Sucursal mayor recaudacion: " + sucursalMayorRecaudacion + " con un total de " + sucursalMayorRecaudacion.totalVentas() + " euros");


    }
}
