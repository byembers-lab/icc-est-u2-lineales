package stacks.exercises;

public class StackEjercicio04 {

    private int[] datos;
    private int size;

    private void iniciarPila(int capacidad) {
        if (capacidad <= 0) {
            throw new IllegalArgumentException("Capacidad inválida");
        }
        datos = new int[capacidad];
        size = 0;
    }

    private void push(int valor) {
        if (size == datos.length) {
            throw new IllegalStateException("Pila llena");
        }
        datos[size] = valor;
        size++;
    }

    private int pop() {
        int valor = peek();
        size--;
        return valor;
    }

    private int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Pila vacía");
        }
        return datos[size - 1];
    }

    private int size() {
        return size;
    }

    private boolean isEmpty() {
        return size == 0;
    }

    private void mostrarPila() {
        System.out.print("[");
        for (int i = 0; i < size; i++) {
            System.out.print(datos[i]);
            if (i < size - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    public void run() {
        System.out.println("\n=== Ejercicio 3.04: Pila de capacidad fija ===");

        iniciarPila(2);
        push(4);
        push(5);
        try {
            push(6);
        } catch (IllegalStateException e) {
            System.out.print("Rechazado push(6): " + e.getMessage() + " -> ");
            mostrarPila();
        }

        iniciarPila(1);
        push(8);
        int sacado = pop();
        push(9);
        System.out.print("Retorno pop: " + sacado + " -> ");
        mostrarPila();

        pop();
        try {
            pop();
        } catch (IllegalStateException e) {
            System.out.println("Rechazado pop en vacía: " + e.getMessage() + " (size=" + size() + ")");
        }
    }
}
