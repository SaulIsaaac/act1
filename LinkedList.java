import java.util.NoSuchElementException;

public class LinkedList<T> {
    private Node<T> head;
    private Node<T> tail;
    private boolean isDoubly;
    private boolean isCircular;

    public LinkedList(boolean isDoubly, boolean isCircular) {
        this.isDoubly = isDoubly;
        this.isCircular = isCircular;
        this.head = null;
        this.tail = null;
    }

    // Insertar al final
    public void insert(T data) {
        Node<T> newNode = new Node<>(data);

        if (head == null) {
            head = tail = newNode;
            if (isCircular) tail.next = head;
            return;
        }

        tail.next = newNode;
        if (isDoubly) newNode.prev = tail;
        tail = newNode;

        if (isCircular) tail.next = head;
    }

    // Eliminar un elemento
    public void delete(T data) {
        if (head == null) throw new NoSuchElementException("La lista está vacía.");

        Node<T> current = head;
        Node<T> prev = null;

        do {
            if (current.data.equals(data)) {
                if (current == head) {
                    head = head.next;
                    if (isDoubly && head != null) head.prev = null;
                    if (isCircular && tail != null) tail.next = head;
                    if (head == null) tail = null;
                } else {
                    if (isDoubly && current.next != null) current.next.prev = prev;
                    if (prev != null) prev.next = current.next;
                    if (current == tail) tail = prev;
                }
                return;
            }
            prev = current;
            current = current.next;
        } while (isCircular && current != head);

        throw new NoSuchElementException("Elemento no encontrado.");
    }

    // Buscar un elemento
    public boolean search(T data) {
        if (head == null) return false;

        Node<T> current = head;
        do {
            if (current.data.equals(data)) return true;
            current = current.next;
        } while (isCircular && current != head);

        return false;
    }

    // Mostrar elementos
    public void display() {
        if (head == null) {
            System.out.println("La lista está vacía.");
            return;
        }

        Node<T> current = head;
        System.out.print("[ ");
        do {
            System.out.print(current.data + " ");
            current = current.next;
        } while (isCircular && current != head);

        System.out.println("]");
    }
}
