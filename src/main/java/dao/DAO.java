package dao;

import entities.Clientes;
import entities.Pedidos;
import entities.Productos;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;

public class DAO {

    private EntityManagerFactory emf;
    private EntityManager em;

    public DAO() {
        emf = Persistence.createEntityManagerFactory("default");
        em = emf.createEntityManager();
    }

    public List<Clientes> mostrarClientes() {
        return em.createQuery("FROM Clientes", Clientes.class).getResultList();
    }

    public List<Productos> mostrarProductos() {
        return em.createQuery("FROM Productos", Productos.class).getResultList();
    }

    public List<Pedidos> mostrarPedidos() {
        return em.createQuery("FROM Pedidos", Pedidos.class).getResultList();
    }

    public void insertarCliente(Clientes cliente) {

        em.getTransaction().begin();

        try {

            em.persist(cliente);

            em.getTransaction().commit();

            System.out.println("Cliente insertado correctamente");

        } catch (Exception e) {

            em.getTransaction().rollback();

            System.out.println("Error al insertar cliente");
        }
    }

    public Clientes buscarClientePorId(int id) {

        return em.find(Clientes.class, id);

    }

    public Productos buscarProductoPorId(int id) {

        return em.find(Productos.class, id);

    }

    public void insertarPedido(Pedidos pedido) {

        em.getTransaction().begin();

        try {

            em.persist(pedido);

            em.getTransaction().commit();

            System.out.println("Pedido insertado correctamente");

        } catch (Exception e) {

            em.getTransaction().rollback();

            System.out.println("Error al insertar pedido");

        }

    }

    public List<Pedidos> pedidosPorEstado(String estado) {

        return em.createQuery(
                        "FROM Pedidos WHERE estado = :estado",
                        Pedidos.class
                )
                .setParameter("estado", estado)
                .getResultList();
    }

    public void borrarProducto(int idProducto) {

        Productos producto =
                em.find(Productos.class, idProducto);

        if (producto == null) {

            System.out.println("Producto no encontrado");
            return;

        }

        em.getTransaction().begin();

        try {

            em.remove(producto);

            em.getTransaction().commit();

            System.out.println("Producto borrado correctamente");

        } catch (Exception e) {

            em.getTransaction().rollback();

            System.out.println(
                    "Error al borrar producto. " +
                            "Puede que tenga pedidos asociados."
            );

        }

    }

    public List<Pedidos> pedidosDeCliente(int idCliente) {

        return em.createQuery(
                        "FROM Pedidos WHERE idCliente = :id",
                        Pedidos.class
                )
                .setParameter("id", idCliente)
                .getResultList();

    }

    public Object importeTotalCliente(int idCliente) {

        return em.createQuery(
                        "SELECT SUM(pr.precio * p.cantidad) " +
                                "FROM Pedidos p, Productos pr " +
                                "WHERE p.idProducto = pr.idProducto " +
                                "AND p.idCliente = :id"
                )
                .setParameter("id", idCliente)
                .getSingleResult();
    }

    public List<Object[]> cantidadPedidosPorCliente() {

        return em.createQuery(
                "SELECT idCliente, COUNT(*) " +
                        "FROM Pedidos " +
                        "GROUP BY idCliente",
                Object[].class
        ).getResultList();
    }

    public List<Object[]> totalGastadoClientes() {

        return em.createQuery(
                "SELECT p.idCliente, " +
                        "SUM(pr.precio * p.cantidad) " +
                        "FROM Pedidos p, Productos pr " +
                        "WHERE p.idProducto = pr.idProducto " +
                        "GROUP BY p.idCliente",
                Object[].class
        ).getResultList();

    }

    public List<Object[]> productoMasVendido() {

        return em.createQuery(
                "SELECT idProducto, SUM(cantidad) " +
                        "FROM Pedidos " +
                        "GROUP BY idProducto " +
                        "ORDER BY SUM(cantidad) DESC",
                Object[].class
        ).getResultList();

    }

    public List<Clientes> clientesConPedidosPendientes() {

        return em.createQuery(
                "SELECT DISTINCT c " +
                        "FROM Clientes c, Pedidos p " +
                        "WHERE c.idCliente = p.idCliente " +
                        "AND p.estado = 'Pendiente'",
                Clientes.class
        ).getResultList();

    }

    public List<Productos> productosConStockBajo() {

        return em.createQuery(
                "FROM Productos WHERE stock < 10",
                Productos.class
        ).getResultList();

    }

    public List<Object[]> numeroPedidosPorEstado() {

        return em.createQuery(
                "SELECT estado, COUNT(*) " +
                        "FROM Pedidos " +
                        "GROUP BY estado",
                Object[].class
        ).getResultList();

    }

    public List<Object[]> productoMasRentable() {

        return em.createQuery(
                "SELECT p.idProducto, " +
                        "SUM(pr.precio * p.cantidad) " +
                        "FROM Pedidos p, Productos pr " +
                        "WHERE p.idProducto = pr.idProducto " +
                        "GROUP BY p.idProducto " +
                        "ORDER BY SUM(pr.precio * p.cantidad) DESC",
                Object[].class
        ).getResultList();

    }
}