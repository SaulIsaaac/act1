import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean isDoubly = false, isCircular = false;

        System.out.println("=== Sistema de Listas Enlazadas ===");
        System.out.println("1. Lista simplemente enlazada");
        System.out.println("2. Lista doblemente enlazada");
        System.out.println("3. Lista circular");
        System.out.print("Selecciona el tipo de lista: ");
        int tipoLista = sc.nextInt();
        sc.nextLine();

        switch (tipoLista) {
            case 1 -> { isDoubly = false; isCircular = false; }
            case 2 -> { isDoubly = true; isCircular = false; }
            case 3 -> { isDoubly = false; isCircular = true; }
            default -> { System.out.println("Opción no válida."); return; }
        }

        LinkedList<Object> lista = new LinkedList<>(isDoubly, isCircular);
        int opcion;

        do {
            System.out.println("\n--- Menú Principal ---");
            System.out.println("1. Insertar elemento");
            System.out.println("2. Eliminar elemento");
            System.out.println("3. Buscar elemento");
            System.out.println("4. Mostrar lista");
            System.out.println("5. Ejemplos de tipos de datos");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> {
                    System.out.print("Ingresa un elemento (texto): ");
                    String dato = sc.nextLine();
                    lista.insert(dato);
                }
                case 2 -> {
                    System.out.print("Ingresa el elemento a eliminar: ");
                    String dato = sc.nextLine();
                    try {
                        lista.delete(dato);
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
                case 3 -> {
                    System.out.print("Elemento a buscar: ");
                    String dato = sc.nextLine();
                    System.out.println(lista.search(dato) ? "Elemento encontrado." : "Elemento no encontrado.");
                }
                case 4 -> lista.display();
                case 5 -> mostrarEjemplos();
                case 0 -> System.out.println("Saliendo del programa...");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);

        sc.close();
    }

    public static void mostrarEjemplos() {
        System.out.println("\n--- Ejemplos de tipos de datos ---");
        DataTypeExamples.ejemplosPrimitivos();
        DataTypeExamples.ejemplosCadenas();
        DataTypeExamples.ejemplosContactos();
    }
}
