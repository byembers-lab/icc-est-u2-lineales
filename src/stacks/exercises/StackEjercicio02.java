package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio02 {

    private String reverse(String text) {
        Deque<Character> pila = new ArrayDeque<>();

        for (int i = 0; i < text.length(); i++) {
            pila.push(text.charAt(i));
        }

        String invertida = "";
        while (!pila.isEmpty()) {
            invertida = invertida + pila.pop();
        }
        return invertida;
    }

    public void run() {
        System.out.println("\n=== Ejercicio 3.02: Inversión de caracteres ===");

        System.out.println("Java -> " + reverse("Java"));
        System.out.println("a b -> " + reverse("a b"));
        System.out.println("vacía -> '" + reverse("") + "'");
        // Caso adicional
        System.out.println("Hola123 -> " + reverse("Hola123"));
    }
}
