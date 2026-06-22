import java.util.Objects;

public class ProductoAlimenticio extends Producto {

    // Atributos propios de esta subclase
    private String fechaVencimiento;
    private int calorias;

    /**
     * Constructor de ProductoAlimenticio.
     *
     * @param id               identificador único del producto
     * @param nombre           nombre del producto
     * @param precio           precio del producto
     * @param fechaVencimiento fecha de vencimiento (ej: "2026-09-15")
     * @param calorias         cantidad de calorías del producto
     */
    public ProductoAlimenticio(int id, String nombre, double precio,
                                String fechaVencimiento, int calorias) {
        super(id, nombre, precio);
        this.fechaVencimiento = fechaVencimiento;
        this.calorias = calorias;
    }

    // Getters y setters.

    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(String fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public int getCalorias() {
        return calorias;
    }

    public void setCalorias(int calorias) {
        this.calorias = calorias;
    }

    // Sobreescribe mostrarInfo() de Producto para mostrar también los atributos propios de esta subclase (se aprovecha el toString() ya sobreescrito).
    @Override
    public void mostrarInfo() {
        System.out.println(toString());
    }

    
    // Compara este objeto con otro, primero valida los atributos heredados con super.equals()
    // y luego compara los propios de esta subclase.
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false; // compara id, nombre y precio
        ProductoAlimenticio that = (ProductoAlimenticio) o;
        return calorias == that.calorias
                && Objects.equals(fechaVencimiento, that.fechaVencimiento);
    }

     //Combina el hash de la clase padre con los atributos
     // propios de esta subclase.
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), fechaVencimiento, calorias);
    }

     // Muestra todos los atributos: los heredados (usando los
     // getters de Producto) y los propios de esta subclase.
    @Override
    public String toString() {
        return "ProductoAlimenticio{" +
                "id=" + getId() +
                ", nombre='" + getNombre() + '\'' +
                ", precio=" + getPrecio() +
                ", fechaVencimiento='" + fechaVencimiento + '\'' +
                ", calorias=" + calorias +
                '}';
    }
}
