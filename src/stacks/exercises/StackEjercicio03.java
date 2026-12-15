package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class StackEjercicio03 {

    private int[] extraerUltimos(Deque<Integer> pila, int k) {
        int cantidad = Math.min(k, pila.size());
        int[] extraidos = new int[cantidad];

        for (int i = 0; i < cantidad; i++) {
            extraidos[i] = pila.pop();
        }
        return extraidos;
    }

    public void run() {
        System.out.println("\n=== Ejercicio 3.03: Extracción de los últimos k elementos ===");

        Deque<Integer> p1 = new ArrayDeque<>();
        p1.push(1);
        p1.push(2);
        p1.push(3);
        int[] res1 = extraerUltimos(p1, 2);
        System.out.println("Extraídos: " + Arrays.toString(res1) + " | Pila: " + p1);

        Deque<Integer> p2 = new ArrayDeque<>();
        p2.push(1);
        int[] res2 = extraerUltimos(p2, 5);
        System.out.println("Extraídos: " + Arrays.toString(res2) + " | Pila: " + p2);

        Deque<Integer> p3 = new ArrayDeque<>();
        p3.push(1);
        int[] res3 = extraerUltimos(p3, 0);
        System.out.println("Extraídos: " + Arrays.toString(res3) + " | Pila: " + p3);

        Deque<Integer> p4 = new ArrayDeque<>();
        p4.push(10);
        p4.push(20);
        int[] res4 = extraerUltimos(p4, 2);
        System.out.println("Extraídos: " + Arrays.toString(res4) + " | Pila: " + p4);
    }
}
