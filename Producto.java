import java.util.Objects;

public class Producto {

    // Encapsulación: no se puede acceder directamente desde fuera de la clase, solo a través de los getters y setters.
    private int id;
    private String nombre;
    private double precio;

    /**
     * Constructor de Producto.
     * @param id     identificador único del producto
     * @param nombre nombre del producto
     * @param precio precio del producto
     */
    public Producto(int id, String nombre, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
    }

    // Getters y setters (encapsulación)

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

    // Muestra por consola la información del producto, las subclases sobreescriben este método para agregar sus propios atributos a la salida.
    public void mostrarInfo() {
        System.out.println(toString());
    }

    // Compara este producto con otro objeto; Dos productos son iguales si son de la misma clase exacta y tienen el mismo id, nombre y precio.
    @Override
    public boolean equals(Object o) {
        if (this == o) return true; // misma referencia en memoria
        if (o == null || getClass() != o.getClass()) return false; // distinta clase
        Producto producto = (Producto) o;
        return id == producto.id
                && Double.compare(precio, producto.precio) == 0
                && Objects.equals(nombre, producto.nombre);
    }

    // Genera el código hash en base a los mismos atributos usados en equals(), como buena práctica de Java.
    @Override
    public int hashCode() {
        return Objects.hash(id, nombre, precio);
    }

    // Representación en texto del producto, usada por mostrarInfo() y al imprimir el objeto directamente.
    @Override
    public String toString() {
        return "Producto{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                '}';
    }
}
