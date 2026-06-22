import java.util.Objects;

/**
 * Representa un producto de tipo electrónico.
 * Hereda los atributos básicos de Producto (id, nombre, precio)
 * y agrega los propios de este tipo de producto.
 */
public class ProductoElectronico extends Producto {

    // Atributos propios de esta subclase
    private String marca;
    private int mesesGarantia;

    /**
     * Constructor de ProductoElectronico.
     * Llama al constructor de la clase padre (super) para
     * inicializar los atributos heredados.
     *
     * @param id            identificador único del producto
     * @param nombre        nombre del producto
     * @param precio        precio del producto
     * @param marca         marca del producto (ej: "Lenovo")
     * @param mesesGarantia meses de garantía del producto
     */
    public ProductoElectronico(int id, String nombre, double precio,
                                String marca, int mesesGarantia) {
        super(id, nombre, precio);
        this.marca = marca;
        this.mesesGarantia = mesesGarantia;
    }

    // Getters y setters.

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getMesesGarantia() {
        return mesesGarantia;
    }

    public void setMesesGarantia(int mesesGarantia) {
        this.mesesGarantia = mesesGarantia;
    }

    
     // Sobreescribe mostrarInfo() de Producto para mostrar también los atributos propios de esta subclase
     // (se aprovecha el toString() ya sobreescrito).
    @Override
    public void mostrarInfo() {
        System.out.println(toString());
    }

    //  Compara este objeto con otro.
    // Primero valida los atributos heredados con super.equals()
    // y luego compara los propios de esta subclase.
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false; // compara id, nombre y precio
        ProductoElectronico that = (ProductoElectronico) o;
        return mesesGarantia == that.mesesGarantia
                && Objects.equals(marca, that.marca);
    }

    // Combina el hash de la clase padre con los atributos propios de esta subclase.
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), marca, mesesGarantia);
    }

    // Muestra todos los atributos: los heredados (usando los
    // getters de Producto) y los propios de esta subclase.
    @Override
    public String toString() {
        return "ProductoElectronico{" +
                "id=" + getId() +
                ", nombre='" + getNombre() + '\'' +
                ", precio=" + getPrecio() +
                ", marca='" + marca + '\'' +
                ", mesesGarantia=" + mesesGarantia +
                '}';
    }
}
