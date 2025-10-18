public class Producto {

  //pasar variables a private
  private int id;
  private  String nombre;
  private double precio;
  private int cantidadStock;

  // metodo constructor
  public Producto(int idProducto, String nombreProducto, double precioProducto, int stockProducto) {
    this.id = idProducto;
    this.nombre = nombreProducto;
    this.precio = precioProducto;
    this.cantidadStock = stockProducto;
  }

  public boolean coincideId(int id) {
    return this.id == id;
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

  public double getPrecio() {
    return precio;
  }

  public void setPrecio(double precio) {
    this.precio = precio;
  }

  public int getCantidadStock() {
    return cantidadStock;
  }

  public void setCantidadStock(int cantidadStock) {
    this.cantidadStock = cantidadStock;
  }
}
