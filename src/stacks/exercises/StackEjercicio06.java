package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio06 {

    private Deque<Integer> copiarPila(Deque<Integer> original) {
        Deque<Integer> aux = new ArrayDeque<>();
        Deque<Integer> copia = new ArrayDeque<>();

        while (!original.isEmpty()) {
            aux.push(original.pop());
        }

        while (!aux.isEmpty()) {
            int valor = aux.pop();
            original.push(valor);
            copia.push(valor);
        }

        return copia;
    }

    public void run() {
        System.out.println("\n=== Ejercicio 3.06: Copia independiente de una pila ===");

        Deque<Integer> p1 = new ArrayDeque<>();
        p1.push(1);
        p1.push(2);
        p1.push(3);
        Deque<Integer> c1 = copiarPila(p1);
        c1.pop(); 
        System.out.println("Original: " + p1 + " | Copia modificada: " + c1);

        Deque<Integer> p2 = new ArrayDeque<>();
        Deque<Integer> c2 = copiarPila(p2);
        System.out.println("Original vacía: " + p2 + " | Copia vacía: " + c2);

        Deque<Integer> p3 = new ArrayDeque<>();
        p3.push(5);
        p3.push(5);
        Deque<Integer> c3 = copiarPila(p3);
        System.out.println("Original: " + p3 + " | Copia: " + c3);
    }
}