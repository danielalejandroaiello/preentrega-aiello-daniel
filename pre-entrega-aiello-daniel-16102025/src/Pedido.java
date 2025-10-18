import java.util.ArrayList;

/*
Definiciones futuras para proxima entrega
 */
public class Pedido {

  //private int contadorProductos;
  private ArrayList<Producto> productos;

  public Pedido(){
    productos = new ArrayList<>();
  }

  public void agregarProducto(Producto producto){
    productos.add(producto);
  }

  public void listarProductos(){
   // Producto.mostrarListadoProductos(productos);
  }

}
