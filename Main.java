import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// ======================
// CLASE ARTICULO
// ======================

class Articulo {

    private int id;
    private String nombre;

    public Articulo(
        int id,
        String nombre) {

        this.id = id;
        this.nombre = nombre;
    }

    public int getId() {

        return id;
    }

    public void setId(int id) {

        if(id > 0) {

            this.id = id;
        }
    }

    public String getNombre() {

        return nombre;
    }

    public void setNombre(String nombre) {

        if(nombre != null &&
           !nombre.trim().isEmpty()) {

            this.nombre = nombre;
        }
    }
}

// ======================
// CLASE PRODUCTO
// ======================

class Producto extends Articulo {

    private double precio;

    public Producto(
        int id,
        String nombre,
        double precio) {

        super(id, nombre);

        this.precio = precio;
    }

    public double getPrecio() {

        return precio;
    }

    public void setPrecio(double precio) {

        if(precio > 0) {

            this.precio = precio;
        }
    }

    // METODO BASE

    public double calcularPrecioFinal() {

        return precio;
    }

    @Override
    public String toString() {

        return getNombre() +
               " - $" +
               calcularPrecioFinal();
    }
}

// ======================
// PRODUCTO ESCOLAR
// ======================

class ProductoEscolar extends Producto {

    public ProductoEscolar(
        int id,
        String nombre,
        double precio) {

        super(id, nombre, precio);
    }

    // DESCUENTO

    @Override
    public double calcularPrecioFinal() {

        return getPrecio() * 0.90;
    }
}

// ======================
// PRODUCTO OFICINA
// ======================

class ProductoOficina extends Producto {

    public ProductoOficina(
        int id,
        String nombre,
        double precio) {

        super(id, nombre, precio);
    }

    // IMPUESTO

    @Override
    public double calcularPrecioFinal() {

        return getPrecio() * 1.15;
    }
}

// ======================
// DETALLE VENTA
// ======================

class DetalleVenta {

    private Producto producto;
    private int cantidad;
    private double precioUnitario;

    public DetalleVenta(
        Producto producto,
        int cantidad) {

        this.producto = producto;
        this.cantidad = cantidad;

        this.precioUnitario =
            producto.calcularPrecioFinal();
    }

    public Producto getProducto() {

        return producto;
    }

    public int getCantidad() {

        return cantidad;
    }

    public double getPrecioUnitario() {

        return precioUnitario;
    }

    public double getSubtotal() {

        return precioUnitario * cantidad;
    }

    @Override
    public String toString() {

        return producto.getNombre() +
               " x" +
               cantidad +
               " - $" +
               getSubtotal();
    }
}

// ======================
// CLASE VENTA
// ======================

class Venta {

    private int folio;
    private String fecha;

    private List<DetalleVenta> detalles;

    public Venta(
        int folio,
        String fecha) {

        this.folio = folio;
        this.fecha = fecha;

        detalles =
            new ArrayList<DetalleVenta>();
    }

    // METODO ORIGINAL

    public void agregarDetalle(
        DetalleVenta detalle) {

        detalles.add(detalle);
    }

    // SOBRECARGA

    public void agregarDetalle(
        Producto producto,
        int cantidad) {

        DetalleVenta detalle =
            new DetalleVenta(
                producto,
                cantidad);

        detalles.add(detalle);
    }

    public double calcularTotal() {

        double total = 0;

        int i = 0;

        while(i < detalles.size()) {

            total =
                total +
                detalles
                .get(i)
                .getSubtotal();

            i++;
        }

        return total;
    }

//generarTicket

    public String generarTicket() {

        String ticket = "";

        ticket +=
            "\n========= TICKET ===============\n";

        ticket +=
            "Folio: " +
            folio +
            "\n";

        ticket +=
            "Fecha: " +
            fecha +
            "\n";

        ticket +=
            "----------------------\n";

        int i = 0;

        while(i < detalles.size()) {

            ticket +=
                detalles
                .get(i)
                .toString()
                + "\n";

            i++;
        }

        ticket +=
            "----------------------\n";

        ticket +=
            "TOTAL: $" +
            calcularTotal()
            + "\n";
            
        ticket += "==============================\n";
        
        ticket +="Gracias por realizar\n";
        ticket +="su compra en\n";
        ticket +="Papeleria Milk <3\n";
        
        ticket +="==============================\n";

        return ticket;
    }
}

// ======================
// CONTROLADOR PRODUCTO
// ======================

class ControladorProducto {

    private List<Producto> catalogo;

    public ControladorProducto() {

        catalogo =
            new ArrayList<Producto>();

        catalogo.add(
            new ProductoEscolar(
                1,
                "Cuaderno",
                25));

        catalogo.add(
            new ProductoEscolar(
                2,
                "Lapiz",
                10));

        catalogo.add(
            new ProductoEscolar(
                3,
                "Hojas de color",
                150));

        catalogo.add(
            new ProductoEscolar(
                4,
                "Plumines",
                250));

        catalogo.add(
            new ProductoOficina(
                5,
                "Engrapadora",
                80));

        catalogo.add(
            new ProductoOficina(
                6,
                "Calculadora",
                150));

        catalogo.add(
            new ProductoOficina(
                7,
                "Grapas",
                275));

        catalogo.add(
            new ProductoOficina(
                8,
                "Portadocumentos",
                300));
    }

    public List<Producto>
        listarProductos() {

        return catalogo;
    }

    public Producto
        buscarProductoPorId(
            int id) {

        int i = 0;

        while(i < catalogo.size()) {

            Producto p =
                catalogo.get(i);

            if(p.getId() == id) {

                return p;
            }

            i++;
        }

        return null;
    }
}

// ======================
// CONTROLADOR VENTA
// ======================

class ControladorVenta {

    private Venta ventaActual;

    private ControladorProducto
        controladorProducto;

    private static int siguienteFolio = 1;

    public ControladorVenta(
        ControladorProducto cp) {

        controladorProducto = cp;
    }

    public void iniciarNuevaVenta() {

        ventaActual =
            new Venta(
                siguienteFolio,
                "24/05/2026");

        siguienteFolio++;
    }

    public boolean agregarProducto(
        int idProducto,
        int cantidad) {

        Producto p =
            controladorProducto
            .buscarProductoPorId(
                idProducto);

        if(p == null) {

            return false;
        }

        if(cantidad <= 0) {

            return false;
        }

        ventaActual.agregarDetalle(
            p,
            cantidad);

        return true;
    }

    public double getTotalActual() {

        if(ventaActual != null) {

            return
                ventaActual
                .calcularTotal();
        }

        return 0;
    }

    public String finalizarVenta() {

        String ticket =
            ventaActual
            .generarTicket();

        ventaActual = null;

        return ticket;
    }
}

// ======================
// CLASE PRINCIPAL
// ======================

public class Main {

    static Scanner sc =
        new Scanner(System.in);

    public static void main(
        String[] args) {

        ControladorProducto cp =
            new ControladorProducto();

        ControladorVenta cv =
            new ControladorVenta(cp);

        int opcion;

        do {

            limpiarPantalla();

            System.out.println(
                "==============================");

            System.out.println(
                "      PAPELERIA MILK");

            System.out.println(
                "==============================");

            System.out.println(
                "1. Ver productos");

            System.out.println(
                "2. Comprar productos");

            System.out.println(
                "3. Reporte polimorfico");

            System.out.println(
                "0. Salir");

            opcion =
                leerEntero(
                    "Seleccione opcion: ");

            switch(opcion) {

                case 1:

                    mostrarProductos(cp);

                break;

                case 2:

                    comprar(cp, cv);

                break;

                case 3:

                    reporteProductos();

                break;

                case 0:

                    System.out.println(
                        "Saliendo...");

                break;

                default:

                    System.out.println(
                        "Opcion invalida");

                    pausa();
            }

        } while(opcion != 0);
    }

    // ======================
    // VER PRODUCTOS
    // ======================

    public static void mostrarProductos(
        ControladorProducto cp) {

        boolean regresar = false;

        while(!regresar) {

            limpiarPantalla();

            System.out.println(
                "===== PRODUCTOS =====");

            List<Producto> productos =
                cp.listarProductos();

            int i = 0;

            while(i < productos.size()) {

                Producto p =
                    productos.get(i);

                System.out.println(

                    p.getId() +
                    ". " +
                    p.getNombre() +
                    " $" +
                    p.calcularPrecioFinal());

                i++;
            }

            System.out.println();

            System.out.println(
                "0. Regresar");

            int opcion =
                leerEntero(
                    "Seleccione opcion: ");

            if(opcion == 0) {

                regresar = true;
            }
        }
    }

    // ======================
    // LISTA PRODUCTOS
    // ======================

    public static void
        mostrarListaProductos(
            ControladorProducto cp) {

        List<Producto> productos =
            cp.listarProductos();

        int i = 0;

        while(i < productos.size()) {

            Producto p =
                productos.get(i);

            System.out.println(

                p.getId() +
                ". " +
                p.getNombre() +
                " $" +
                p.calcularPrecioFinal());

            i++;
        }
    }

    // ======================
    // COMPRAR
    // ======================

    public static void comprar(
        ControladorProducto cp,
        ControladorVenta cv) {

        cv.iniciarNuevaVenta();

        boolean continuar = true;

        while(continuar) {

            limpiarPantalla();

            System.out.println(
                "===== COMPRAR =====");

            mostrarListaProductos(cp);

            System.out.println();

            System.out.println(
                "0. Regresar");

            int id =
                leerEntero(
                    "ID producto: ");

            // REGRESAR

            if(id == 0) {

                continuar = false;

                break;
            }

            int cantidad =
                leerEntero(
                    "Cantidad: ");

            boolean agregado =
                cv.agregarProducto(
                    id,
                    cantidad);

            if(agregado) {

                System.out.println(
                    "Producto agregado");
                    
                System.out.println("Total acumulado: $" + cv.getTotalActual());

            } else {

                System.out.println(
                    "Error");
            }

            System.out.print(
                "Agregar otro? S/N: ");

            String r =
                sc.nextLine();

            if(!r.equalsIgnoreCase("S")) {

                continuar = false;
            }
        }

        // MOSTRAR TICKET

        if(cv.getTotalActual() > 0) {
            
            System.out.println();
            
            System.out.println("¿Desea confirmar la compra?");
            
            System.out.println("ENTER = confirmar");
            
            System.out.println("Escriba N para cancelar la compra");
            
            String confirmar = sc.nextLine();
            
            //Confirmar compra 
            
            if(confirmar.isEmpty()) {
                
                limpiarPantalla();
                
                System.out.println(cv.finalizarVenta());
                
            } else {
                
                System.out.println();
                
                System.out.println("Compra cancelada");
            }
            
            pausa();
            }
        }

    // ======================
    // REPORTE POLIMORFICO
    // ======================

    public static void
        reporteProductos() {

        Producto[] productos =
            new Producto[8];

        productos[0] =
            new ProductoEscolar(
                1,
                "Cuaderno",
                25);

        productos[1] =
            new ProductoEscolar(
                2,
                "Lapiz",
                10);

        productos[2] =
            new ProductoEscolar(
                3,
                "Hojas de color",
                150);

        productos[3] =
            new ProductoEscolar(
                4,
                "Plumines",
                250);

        productos[4] =
            new ProductoOficina(
                5,
                "Engrapadora",
                80);

        productos[5] =
            new ProductoOficina(
                6,
                "Calculadora",
                150);

        productos[6] =
            new ProductoOficina(
                7,
                "Grapas",
                275);

        productos[7] =
            new ProductoOficina(
                8,
                "Portadocumentos",
                300);

        double total = 0;

        limpiarPantalla();

        System.out.println(
            "===== REPORTE =====");

        System.out.println();

        int i = 0;

        while(i < productos.length) {

            Producto p =
                productos[i];

            double precioFinal =
                p.calcularPrecioFinal();

            System.out.println(

                p.getId() +
                " " +
                p.getNombre() +
                " $" +
                precioFinal);

            total += precioFinal;

            i++;
        }

        System.out.println();

        System.out.println(
            "TOTAL: $" +
            total);

        pausa();
    }

    // ======================
    // LEER ENTERO
    // ======================

    public static int leerEntero(
        String mensaje) {

        while(true) {

            try {

                System.out.print(
                    mensaje);

                int numero =
                    Integer.parseInt(
                        sc.nextLine());

                return numero;

            } catch(Exception e) {

                System.out.println(
                    "Ingrese un numero valido");
            }
        }
    }

    // ======================
    // LIMPIAR PANTALLA
    // ======================

    public static void limpiarPantalla() {

        int i = 0;

        while(i < 30) {

            System.out.println();

            i++;
        }
    }

    // ======================
    // PAUSA
    // ======================

    public static void pausa() {

        System.out.println();

        System.out.println(
            "Presione ENTER para continuar...");

        sc.nextLine();
    }
}
