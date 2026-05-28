package entities;

import jakarta.persistence.*;

import java.util.Collection;

@Entity
@Table(name = "clientes")
public class Clientes {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "id_cliente")
    private int idCliente;
    @Basic
    @Column(name = "nombre")
    private String nombre;
    @Basic
    @Column(name = "direccion")
    private String direccion;
    @Basic
    @Column(name = "telefono")
    private String telefono;
    @Basic
    @Column(name = "correo")
    private String correo;
    @Basic
    @Column(name = "ciudad")
    private String ciudad;
    @OneToMany(mappedBy = "clientesByIdCliente")
    private Collection<Pedidos> pedidosByIdCliente;

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Clientes clientes = (Clientes) o;

        if (idCliente != clientes.idCliente) return false;
        if (nombre != null ? !nombre.equals(clientes.nombre) : clientes.nombre != null) return false;
        if (direccion != null ? !direccion.equals(clientes.direccion) : clientes.direccion != null) return false;
        if (telefono != null ? !telefono.equals(clientes.telefono) : clientes.telefono != null) return false;
        if (correo != null ? !correo.equals(clientes.correo) : clientes.correo != null) return false;
        if (ciudad != null ? !ciudad.equals(clientes.ciudad) : clientes.ciudad != null) return false;

        return true;
    }

    @Override
    public int hashCode() {
        int result = idCliente;
        result = 31 * result + (nombre != null ? nombre.hashCode() : 0);
        result = 31 * result + (direccion != null ? direccion.hashCode() : 0);
        result = 31 * result + (telefono != null ? telefono.hashCode() : 0);
        result = 31 * result + (correo != null ? correo.hashCode() : 0);
        result = 31 * result + (ciudad != null ? ciudad.hashCode() : 0);
        return result;
    }

    @Override
    public String toString() {
        return "Clientes{" +
                "idCliente=" + idCliente +
                ", nombre='" + nombre + '\'' +
                ", direccion='" + direccion + '\'' +
                ", telefono='" + telefono + '\'' +
                ", correo='" + correo + '\'' +
                ", ciudad='" + ciudad + '\'' +
                '}';
    }

    public Collection<Pedidos> getPedidosByIdCliente() {
        return pedidosByIdCliente;
    }

    public void setPedidosByIdCliente(Collection<Pedidos> pedidosByIdCliente) {
        this.pedidosByIdCliente = pedidosByIdCliente;
    }
}
