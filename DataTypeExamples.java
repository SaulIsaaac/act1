class Contact {
    String nombre;
    String direccion;
    String telefono;

    public Contact(String nombre, String direccion, String telefono) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return nombre + " | " + direccion + " | " + telefono;
    }
}

public class DataTypeExamples {
    public static void ejemplosPrimitivos() {
        LinkedList<Integer> lista = new LinkedList<>(false, false);
        lista.insert(10);
        lista.insert(20);
        lista.insert(30);
        System.out.println("\nLista de enteros:");
        lista.display();
    }

    public static void ejemplosCadenas() {
        LinkedList<String> lista = new LinkedList<>(false, false);
        lista.insert("Hola");
        lista.insert("Mundo");
        lista.insert("Java");
        System.out.println("\nLista de cadenas:");
        lista.display();
    }

    public static void ejemplosContactos() {
        LinkedList<Contact> lista = new LinkedList<>(false, false);
        lista.insert(new Contact("Saul", "Calle 123", "555-111-222"));
        lista.insert(new Contact("Ana", "Av. Central 45", "555-333-444"));
        lista.insert(new Contact("Luis", "Zona Norte", "555-666-777"));
        System.out.println("\nLista de contactos:");
        lista.display();
    }

    // Método main opcional para probar solo esta clase
    public static void main(String[] args) {
        System.out.println("=== Ejemplos de tipos de datos ===");
        ejemplosPrimitivos();
        ejemplosCadenas();
        ejemplosContactos();
    }
}
