public class Main {
    public static void main(String[] args) {

        // Objeto de la clase base Producto
        Producto producto = new Producto(1, "Producto generico", 100.0);

        // Objeto de la subclase ProductoAlimenticio
        ProductoAlimenticio alimenticio = new ProductoAlimenticio(
                2, "Leche", 1500.50, "2026-09-15", 150
        );

        // Objeto de la subclase ProductoElectronico
        ProductoElectronico electronico = new ProductoElectronico(
                3, "Notebook", 950000.0, "Lenovo", 12
        );

        System.out.println("--- mostrarInfo() de cada objeto ---");
        // Cada uno llama a su propia versión de mostrarInfo()
        // (cada subclase sobreescribe el método)
        producto.mostrarInfo();
        alimenticio.mostrarInfo();
        electronico.mostrarInfo();

        System.out.println("\n--- Pruebas de equals() ---");

        // Creamos otro ProductoAlimenticio con los mismos datos que "alimenticio" para comprobar que equals() los considera iguales aunque sean objetos distintos.
        ProductoAlimenticio otraLeche = new ProductoAlimenticio(
                2, "Leche", 1500.50, "2026-09-15", 150
        );

        // true: mismos atributos y misma clase
        System.out.println("alimenticio.equals(otraLeche): " + alimenticio.equals(otraLeche));

        // false: distinta clase (ProductoAlimenticio vs ProductoElectronico)
        System.out.println("alimenticio.equals(electronico): " + alimenticio.equals(electronico));
    }
}
