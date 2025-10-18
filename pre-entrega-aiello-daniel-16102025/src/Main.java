import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

  final static String ANSI_RESET = "\u001B[0m";
  final static String ANSI_RED = "\u001B[31m";
  final static String ANSI_GREEN = "\u001B[32m";
  final static String ANSI_YELLOW ="\u001B[93m";
  final static String ANSI_PURPLE ="\u001B[35m";
  final static String ANSI_BLUE ="\u001B[34m";
  final static String ANSI_CYAN = "\u001B[36m";
  final static String ANSI_ORANGE = "\u001B[33m";




    public static void main(String[] args) {

       // scanner lo utilizamos para capturar lo que el usuario ingresar por pantalla
      // y lo guardamos en la variable entrada
      Scanner entrada = new Scanner(System.in);

      /*
      creamos un array listado de productos
      con la funcion obtener productos tecnologicos guardamos unos datos
      precargados de productos
      para probar nuestro sistema
      */
      ArrayList<Producto> productosDB = obtenerProductosTecnologicos();


      int idSiguiente = productosDB.size() + 1;

      //guardamos la seleccion del usuario que ingreso por pantalla
      //en nuestro menu el usuario debera ingresar del 0 al 7
      int opcionUsuario;


      //mensaje de inicio de sistema
      System.out.println("*** *** *** *** *** *** *** *** *** *** *** *** ***");
      System.out.println(ANSI_RED + "** Bienvenido a la Pre Entrega de Aiello Daniel **" + ANSI_RESET);
      System.out.println("*** *** *** *** *** *** *** *** *** *** *** *** ***");

      System.out.println("*** *** *** *** *** ***  Menu  *** *** *** *** ***");
      System.out.println("*** *** *** *** *** *** *** *** *** *** *** *** ***");

      //dejo un salto en blanco
      System.out.println();

      label:
      while (true) {
        System.out.println("""
          Ingrese el número equivalente a la opción:
          1 - Crea un Producto
          2 - Listar Productos
          3 - Buscar producto por nombre
          4 - Editar nombre producto
          5 - Borrar producto
          6 - Buscar producto por id
          7 - Acerca del Sistema
          0 - Finaliza el programa
          """);
        opcionUsuario = entrada.nextInt();

        switch (opcionUsuario) {
          case 1 -> {
            crearProducto(idSiguiente, productosDB);
            idSiguiente += 1;
          }
          case 2 -> listarProductos(productosDB);
          case 3 -> buscarProductoPorNombre(productosDB);
          case 4 -> editarProducto(productosDB);
          case 5 -> borrarProducto(productosDB);
          case 6 -> buscarProductoPorId(productosDB);
          case 7 -> acercaDelSistema();
          case 0 -> {

            mostrarBarraProgreso();

            System.out.println(" ");

            System.out.println(ANSI_BLUE + "####################################################"+ ANSI_RESET);
            System.out.println(ANSI_GREEN + "Gracias por utilizar el Sistema de la Pre Entrega!!!"+ ANSI_RESET);
            System.out.println(ANSI_BLUE + "####################################################"+ ANSI_RESET);
            break label; // corta el bucle donde se ejecuta
          }
          default -> System.out.println(ANSI_RED + "Opción incorrecta, intente de nuevo" + ANSI_RESET);
        }
      }
    }

  //validacion con try catch

  public static void crearProducto(int id, ArrayList<Producto> productos) {
    Scanner entrada = new Scanner(System.in);
    System.out.println("Creando Nuevo Producto");
    System.out.print("Ingrese el nombre del nuevo producto: ");
    String nombre = entrada.nextLine();

    double precio = 0;
    boolean precioValido = false;
    while (!precioValido) {
      System.out.println("\u001B[31m*** Si el precio es con decimales por favor ingrese la coma , ***\u001B[0m");
      System.out.print("Ingrese el precio del producto: ");
      String input = entrada.nextLine().replace(",", "."); // Permitir coma o punto decimal
      try {
        precio = Double.parseDouble(input);
        precioValido = true;
      } catch (NumberFormatException e) {
        System.out.println("\u001B[31mError: debe ingresar un número válido.\u001B[0m");
      }
    }

    int cantidad = 0;
    boolean cantidadValida = false;
    while (!cantidadValida) {
      System.out.print("Ingrese el stock del producto: ");
      String input = entrada.nextLine();
      try {
        cantidad = Integer.parseInt(input);
        cantidadValida = true;
      } catch (NumberFormatException e) {
        System.out.println("\u001B[31mError: debe ingresar un número entero válido.\u001B[0m");
      }
    }

    productos.add(new Producto(id, nombre, precio, cantidad));


    System.out.println("\u001B[32m*** PRODUCTO CREADO: " + id + " - " + nombre + " - " + precio + " - " + cantidad + "\u001B[0m");

    pausa();
  }



  public static void acercaDelSistema(){

    System.out.println(ANSI_BLUE + "********************************************************" + ANSI_RESET);
    System.out.println(ANSI_YELLOW + "Sistema creado para la pre Entrega Curso Java BackEnd!!!" + ANSI_RESET);
    System.out.println(ANSI_BLUE + "Autor: Aiello Daniel" + ANSI_RESET);
    System.out.println(ANSI_RED + "Profesor: Marco Avila" + ANSI_RESET);
    System.out.println(ANSI_CYAN + "Version 1.0!" + ANSI_RESET);
    System.out.println(ANSI_BLUE + "********************************************************" + ANSI_RESET);
    System.out.println();
    pausa();
  }

  public static void listarProductos(ArrayList<Producto> productos) {
    System.out.println("***************************************");
    System.out.println("        LISTA DE PRODUCTOS");
    System.out.println("***************************************");

    if (productos == null || productos.isEmpty()) {
      System.out.println("No hay productos para mostrar");
    } else {
      for (Producto producto : productos) {

        //llamado varible no privada
        //System.out.printf("%2d. %s - Precio: $%.2f - Cantidad: %2d%n", producto.id, producto.nombre, producto.precio, producto.cantidadStock);
        //llamado con variable privaca
        System.out.printf("%2d. %s - Precio: $%.2f - Cantidad: %2d%n", producto.getId(), producto.getNombre(), producto.getPrecio(), producto.getCantidadStock());

      }
    }

    System.out.println("***************************************");
    pausa();
  }


  // con validaciones

  public static void buscarProductoPorId(ArrayList<Producto> productos) {
    Scanner entrada = new Scanner(System.in);
    int idBusqueda;

    while (true) {
      System.out.print("Ingrese un ID de producto: ");

      if (entrada.hasNextInt()) {
        idBusqueda = entrada.nextInt();
        entrada.nextLine(); // limpiar el buffer
        break;
      } else {
        System.out.println("Error: Debe ingresar un número entero.");
        entrada.nextLine(); // descartar la entrada incorrecta
      }
    }

    ArrayList<Producto> productosEncontrados = new ArrayList<>();
    for (Producto producto : productos) {
      if (producto.getId() == idBusqueda) {
        productosEncontrados.add(producto);
      }
    }

    listarProductos(productosEncontrados);
  }


  public static void buscarProductoPorNombre(ArrayList<Producto> productos) {
    Scanner entrada = new Scanner(System.in);
    System.out.println("Ingrese un nombre de un producto: ");
    String busqueda = entrada.nextLine();
    ArrayList<Producto> productoEncontrados = new ArrayList<>();

    for (Producto producto : productos) {
      if (estaIncluido(producto.getNombre(), busqueda)) {
        productoEncontrados.add(producto);
      }
    }

    listarProductos(productoEncontrados);
  }



  public static void editarProducto(List<Producto> productos) {
    Scanner entrada = new Scanner(System.in);
    Producto producto = obtenerProductoPorId(productos);

    if (producto == null) {
      System.out.println("No se encontró un producto con ese ID.");
      pausa();
      return;
    }

    String nombreOriginal = producto.getNombre();
    System.out.println("Producto a editar: " + nombreOriginal);

    System.out.print("Ingrese el nuevo nombre: ");
    String nuevoNombre = entrada.nextLine().trim();

    while (nuevoNombre.isEmpty()) {
      System.out.println(  "El nombre no puede estar vacío. Intente nuevamente:" );
      nuevoNombre = entrada.nextLine().trim();

    }

    producto.setNombre(nuevoNombre);

//de %s a %s%n
    System.out.println(ANSI_PURPLE +"El nombre del producto cambió: " + ANSI_RESET);
    System.out.println(nombreOriginal);
    System.out.println("a: ");
    System.out.println(nuevoNombre);    System.out.println();
    pausa();
  }



  public static void borrarProducto(List<Producto> productos) {
    Scanner entrada = new Scanner(System.in);
    Producto producto = obtenerProductoPorId(productos);

    if (producto == null) {
      System.out.println(ANSI_RED + "No se encontró un producto con el ID indicado." + ANSI_RESET);
      pausa();
      return; // Salimos del método sin intentar borrar
    }

    String nombreOriginal = producto.getNombre();
    System.out.println(ANSI_RED + "Producto a borrar:"+ ANSI_RESET);
    System.out.println(nombreOriginal);

    // Confirmar con el usuario (opcional)
    System.out.print("¿Seguro que desea borrar este producto? (s/n): ");
    String respuesta = entrada.nextLine();
    if (!respuesta.equalsIgnoreCase("s")) {
      System.out.println(ANSI_YELLOW + "Operación cancelada." + ANSI_RESET);
      pausa();
      return;
    }

    // aca borramos el producto
    productos.remove(producto);
    System.out.println(ANSI_GREEN + "Borrado exitosamente!"+ ANSI_RESET);
    pausa();
  }



  /* UTILIDADES */
  /* Busqueda por id*/

  //con validaciones

  public static Producto obtenerProductoPorId(List<Producto> productos) {
    Scanner entrada = new Scanner(System.in);
    int idBusqueda;

    while (true) {
      System.out.print("Ingrese el ID del producto: ");

      if (entrada.hasNextInt()) {
        idBusqueda = entrada.nextInt();
        entrada.nextLine(); // limpiar el buffer
        break; // Salimos del bucle si el número es válido
      } else {
        System.out.println("Error: Debe ingresar un número entero válido.");
        entrada.nextLine(); // limpiar el texto inválido
      }
    }

    for (Producto producto : productos) {
      if (producto.coincideId(idBusqueda)) {
        return producto;
      }
    }

    return null; // No se encontró el producto
  }

  public static boolean estaIncluido(String nombreCompleto, String nombreParcial) {
    String nombreCompletoFormateado = formatoBusqueda(nombreCompleto);

    return nombreCompletoFormateado.contains(formatoBusqueda(nombreParcial));
  }

  public static String formatoBusqueda(String texto) {
    return texto.trim().toLowerCase();
  }

  //creamos una funcion pausa
  public static void pausa() {
    Scanner entrada = new Scanner(System.in);
    System.out.println("Pulse ENTER para continuar...");
    entrada.nextLine();

  }

  public static ArrayList<Producto> obtenerProductosTecnologicos() {
    ArrayList<Producto> productos = new ArrayList<>();

    productos.add(new Producto(1, "Laptop Lenovo ThinkPad X1 Carbon",1.5,10));
    productos.add(new Producto(2, "Mouse inalámbrico Logitech MX Master 3",2.5,20));
    productos.add(new Producto(3, "Teclado mecánico Razer BlackWidow V4",3.5,30));
    productos.add(new Producto(4, "Monitor LG UltraWide 34 pulgadas",4.5,40));
    productos.add(new Producto(5, "Smartphone Samsung Galaxy S23 Ultra",5.5,50));
    productos.add(new Producto(6, "Tablet Apple iPad Pro 12.9",6.5,60));
    productos.add(new Producto(7, "Disco duro externo Seagate 2TB",7.5,70));
    productos.add(new Producto(8, "Memoria RAM Corsair Vengeance 16GB",8.5,80));
    productos.add(new Producto(9, "Cargador inalámbrico Belkin Boost Up",9.5,90));
    productos.add(new Producto(10, "Auriculares Bluetooth Sony WH-1000XM5",10.5,100));
    productos.add(new Producto(11,"nombreDaniel",11.5,120));

    return productos;

    }

  public static void mostrarBarraProgreso() {
    int total = 30; // largo de la barra
    for (int i = 0; i <= total; i++) {
      int porcentaje = (i * 100) / total;
      String barra = "=".repeat(i) + " ".repeat(total - i);
      System.out.printf(ANSI_PURPLE + "\rCerrando aplicación [%s] %d%%" + ANSI_RESET, barra, porcentaje);
      try {
        Thread.sleep(100);
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
      }

    }

  }

}