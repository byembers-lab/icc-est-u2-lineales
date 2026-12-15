package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio01 {

    private void consultarUltimo(Deque<Integer> pila) {
        if (pila.isEmpty()) {
            System.out.println("Pila vacía");
        } else {
            System.out.println(pila.peek());
        }
    }

    private void retirarUltimo(Deque<Integer> pila) {
        if (pila.isEmpty()) {
            System.out.println("Pila vacía");
        } else {
            System.out.println(pila.pop());
        }
    }

    public void run() {
        System.out.println();
        System.out.println("=== Ejercicio 3.01: Registro de números ===");

        Deque<Integer> pila1 = new ArrayDeque<>();
        pila1.push(4);
        pila1.push(7);
        consultarUltimo(pila1);
        retirarUltimo(pila1);
        System.out.println("Tamaño final: " + pila1.size());

        Deque<Integer> pila2 = new ArrayDeque<>();
        retirarUltimo(pila2);
        consultarUltimo(pila2);

        Deque<Integer> pila3 = new ArrayDeque<>();
        pila3.push(15);
        retirarUltimo(pila3);
        retirarUltimo(pila3);
        System.out.println("Tamaño final: " + pila3.size());
    }
}
