import dao.DAO;
import entities.Clientes;
import entities.Pedidos;
import entities.Productos;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final DAO dao = new DAO();

    public static void main(String[] args) {
        menu();
    }

    private static void menu() {
        int opcion;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Listar elementos de una tabla");
            System.out.println("2. Añadir nuevo cliente");
            System.out.println("3. Añadir nuevo pedido");
            System.out.println("4. Listar pedidos por estado");
            System.out.println("5. Borrar producto");
            System.out.println("6. Mostrar pedidos de un cliente");
            System.out.println("7. Mostrar importe total de un cliente");
            System.out.println("8. Mostrar cantidad de pedidos por cliente");
            System.out.println("9. Mostrar dinero total gastado de cada cliente");
            System.out.println("10. Producto más vendido");
            System.out.println("11. Clientes con pedidos pendientes");
            System.out.println("12. Productos con stock bajo");
            System.out.println("13. Número de pedidos por estado");
            System.out.println("14. Producto que más dinero ha generado");
            System.out.println("15. Salir");
            System.out.print("Elige una opción: ");

            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    listarTabla();
                    break;
                case 2:
                    insertarCliente();
                    break;
                case 3:
                    insertarPedido();
                    break;
                case 4:
                    listarPedidosPorEstado();
                    break;
                case 5:
                    borrarProducto();
                    break;
                case 6:
                    mostrarPedidosCliente();
                    break;
                case 7:
                    mostrarImporteTotalCliente();
                    break;
                case 8:
                    cantidadPedidosPorCliente();
                    break;
                case 9:
                    totalGastadoClientes();
                    break;
                case 10:
                    productoMasVendido();
                    break;
                case 11:
                    clientesConPedidosPendientes();
                    break;
                case 12:
                    productosConStockBajo();
                    break;
                case 13:
                    numeroPedidosPorEstado();
                    break;
                case 14:
                    productoMasRentable();
                    break;
                case 15:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción pendiente");
                    break;
            }
        } while (opcion != 15);
    }

    private static void listarTabla() {
        System.out.println("\n¿Qué tabla quieres listar?");
        System.out.println("1. Clientes");
        System.out.println("2. Productos");
        System.out.println("3. Pedidos");
        System.out.print("Elige una tabla: ");

        int tabla = sc.nextInt();

        switch (tabla) {
            case 1:
                List<Clientes> clientes = dao.mostrarClientes();
                for (Clientes c : clientes) {
                    System.out.println(c);
                }
                break;

            case 2:
                List<Productos> productos = dao.mostrarProductos();
                for (Productos p : productos) {
                    System.out.println(p);
                }
                break;

            case 3:
                List<Pedidos> pedidos = dao.mostrarPedidos();
                for (Pedidos p : pedidos) {
                    System.out.println(p);
                }
                break;

            default:
                System.out.println("Tabla no válida");
                break;
        }
    }

    private static void insertarCliente() {

        sc.nextLine();

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Dirección: ");
        String direccion = sc.nextLine();

        System.out.print("Teléfono: ");
        String telefono = sc.nextLine();

        System.out.print("Correo: ");
        String correo = sc.nextLine();

        System.out.print("Ciudad: ");
        String ciudad = sc.nextLine();

        Clientes cliente = new Clientes();

        cliente.setNombre(nombre);
        cliente.setDireccion(direccion);
        cliente.setTelefono(telefono);
        cliente.setCorreo(correo);
        cliente.setCiudad(ciudad);

        dao.insertarCliente(cliente);
    }

    private static void insertarPedido() {

        sc.nextLine();

        System.out.print("Fecha (YYYY-MM-DD): ");
        String fechaTexto = sc.nextLine();

        java.sql.Date fecha =
                java.sql.Date.valueOf(fechaTexto);

        System.out.print("ID Cliente: ");
        int idCliente = sc.nextInt();

        Clientes cliente =
                dao.buscarClientePorId(idCliente);

        if (cliente == null) {

            System.out.println("Cliente no encontrado");
            return;
        }

        System.out.print("ID Producto: ");
        int idProducto = sc.nextInt();

        Productos producto =
                dao.buscarProductoPorId(idProducto);

        if (producto == null) {

            System.out.println("Producto no encontrado");
            return;
        }

        System.out.print("Cantidad: ");
        int cantidad = sc.nextInt();

        sc.nextLine();

        System.out.print("Estado: ");
        String estado = sc.nextLine();

        Pedidos pedido = new Pedidos();

        pedido.setFecha(fecha);

        pedido.setIdCliente(idCliente);
        pedido.setIdProducto(idProducto);

        pedido.setCantidad(cantidad);
        pedido.setEstado(estado);

        pedido.setClientesByIdCliente(cliente);
        pedido.setProductosByIdProducto(producto);

        dao.insertarPedido(pedido);

    }

    private static void listarPedidosPorEstado() {

        sc.nextLine();

        System.out.print("Estado: ");
        String estado = sc.nextLine();

        List<Pedidos> pedidos =
                dao.pedidosPorEstado(estado);

        if (pedidos.isEmpty()) {

            System.out.println("No hay pedidos con ese estado");

        } else {

            for (Pedidos p : pedidos) {

                System.out.println(p);
            }
        }
    }

    private static void borrarProducto() {

        System.out.print("ID Producto a borrar: ");
        int idProducto = sc.nextInt();

        dao.borrarProducto(idProducto);

    }

    private static void mostrarPedidosCliente() {

        System.out.print("ID Cliente: ");
        int idCliente = sc.nextInt();

        List<Pedidos> pedidos =
                dao.pedidosDeCliente(idCliente);

        if (pedidos.isEmpty()) {

            System.out.println("Ese cliente no tiene pedidos");

        } else {

            for (Pedidos p : pedidos) {
                System.out.println(p);
            }
        }
    }

    private static void mostrarImporteTotalCliente() {

        System.out.print("ID Cliente: ");
        int idCliente = sc.nextInt();

        Object total =
                dao.importeTotalCliente(idCliente);

        if (total == null) {
            System.out.println("Ese cliente no tiene pedidos");
        } else {
            System.out.println("Importe total del cliente " + idCliente + ": " + total);
        }
    }

    private static void cantidadPedidosPorCliente() {

        List<Object[]> resultados =
                dao.cantidadPedidosPorCliente();

        for (Object[] fila : resultados) {
            System.out.println(
                    "Cliente ID: " + fila[0] + " -> Pedidos: " + fila[1]
            );
        }
    }

    private static void totalGastadoClientes() {

        List<Object[]> resultados =
                dao.totalGastadoClientes();

        for (Object[] fila : resultados) {
            System.out.println("Cliente ID: " + fila[0] + " -> Total gastado: " + fila[1]
            );
        }
    }

    private static void productoMasVendido() {

        List<Object[]> resultados =
                dao.productoMasVendido();

        for (Object[] fila : resultados) {
            System.out.println("Producto ID: " + fila[0] + " -> Unidades vendidas: " + fila[1]);
        }
    }

    private static void clientesConPedidosPendientes() {

        List<Clientes> clientes =
                dao.clientesConPedidosPendientes();

        for (Clientes c : clientes) {
            System.out.println(c);
        }
    }

    private static void productosConStockBajo() {

        List<Productos> productos =
                dao.productosConStockBajo();

        for (Productos p : productos) {
            System.out.println("Productos con menos de 10 unidades: " + p);
        }
    }

    private static void numeroPedidosPorEstado() {

        List<Object[]> resultados =
                dao.numeroPedidosPorEstado();

        for (Object[] fila : resultados) {
            System.out.println("Estado: " + fila[0] + " -> Pedidos: " + fila[1]);
        }
    }

    private static void productoMasRentable() {

        List<Object[]> resultados =
                dao.productoMasRentable();

        for (Object[] fila : resultados) {
            System.out.println("Producto ID: " + fila[0] + " -> Dinero generado: " + fila[1]);
        }
    }


}