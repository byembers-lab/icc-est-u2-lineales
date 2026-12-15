package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio07 {

    private int eliminarValor(Deque<Integer> pila, int objetivo) {
        Deque<Integer> aux = new ArrayDeque<>();
        int eliminados = 0;

        while (!pila.isEmpty()) {
            int valor = pila.pop();
            if (valor == objetivo) {
                eliminados++;
            } else {
                aux.push(valor);
            }
        }

        while (!aux.isEmpty()) {
            pila.push(aux.pop());
        }

        return eliminados;
    }

    public void run() {
        System.out.println("\n=== Ejercicio 3.07: Eliminación de un valor ===");

        Deque<Integer> p1 = new ArrayDeque<>();
        p1.push(2);
        p1.push(4);
        p1.push(2);
        p1.push(7);
        int e1 = eliminarValor(p1, 2);
        System.out.println("Eliminados: " + e1 + " | Pila: " + p1);

        Deque<Integer> p2 = new ArrayDeque<>();
        p2.push(1);
        p2.push(3);
        int e2 = eliminarValor(p2, 8);
        System.out.println("Eliminados: " + e2 + " | Pila: " + p2);

        Deque<Integer> p3 = new ArrayDeque<>();
        p3.push(5);
        p3.push(5);
        int e3 = eliminarValor(p3, 5);
        System.out.println("Eliminados: " + e3 + " | Pila: " + p3);

        Deque<Integer> p4 = new ArrayDeque<>();
        int e4 = eliminarValor(p4, 10);
        System.out.println("Eliminados: " + e4 + " | Pila: " + p4);
    }
}