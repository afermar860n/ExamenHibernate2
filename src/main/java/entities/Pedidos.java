package entities;

import jakarta.persistence.*;

import java.sql.Date;

@Entity
@Table(name = "pedidos")
public class Pedidos {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "id_pedido")
    private int idPedido;
    @Basic
    @Column(name = "fecha")
    private Date fecha;
    @Basic
    @Column(name = "id_cliente")
    private int idCliente;
    @Basic
    @Column(name = "id_producto")
    private int idProducto;
    @Basic
    @Column(name = "cantidad")
    private int cantidad;
    @Basic
    @Column(name = "estado")
    private String estado;
    @ManyToOne
    @JoinColumn(name = "id_cliente", referencedColumnName = "id_cliente", nullable = false, insertable = false, updatable = false)
    private Clientes clientesByIdCliente;
    @ManyToOne
    @JoinColumn(name = "id_producto", referencedColumnName = "id_producto", nullable = false, insertable = false, updatable = false)
    private Productos productosByIdProducto;

    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Pedidos pedidos = (Pedidos) o;

        if (idPedido != pedidos.idPedido) return false;
        if (idCliente != pedidos.idCliente) return false;
        if (idProducto != pedidos.idProducto) return false;
        if (cantidad != pedidos.cantidad) return false;
        if (fecha != null ? !fecha.equals(pedidos.fecha) : pedidos.fecha != null) return false;
        if (estado != null ? !estado.equals(pedidos.estado) : pedidos.estado != null) return false;

        return true;
    }

    @Override
    public int hashCode() {
        int result = idPedido;
        result = 31 * result + (fecha != null ? fecha.hashCode() : 0);
        result = 31 * result + idCliente;
        result = 31 * result + idProducto;
        result = 31 * result + cantidad;
        result = 31 * result + (estado != null ? estado.hashCode() : 0);
        return result;
    }

    @Override
    public String toString() {
        return "Pedidos{" +
                "idPedido=" + idPedido +
                ", fecha=" + fecha +
                ", idCliente=" + idCliente +
                ", idProducto=" + idProducto +
                ", cantidad=" + cantidad +
                ", estado='" + estado + '\'' +
                '}';
    }

    public Clientes getClientesByIdCliente() {
        return clientesByIdCliente;
    }

    public void setClientesByIdCliente(Clientes clientesByIdCliente) {
        this.clientesByIdCliente = clientesByIdCliente;
    }

    public Productos getProductosByIdProducto() {
        return productosByIdProducto;
    }

    public void setProductosByIdProducto(Productos productosByIdProducto) {
        this.productosByIdProducto = productosByIdProducto;
    }
}
