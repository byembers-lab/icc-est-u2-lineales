package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio05 {

    private String aBinario(int numero) {
        if (numero == 0) {
            return "0";
        }

        Deque<Integer> residuos = new ArrayDeque<>();
        while (numero > 0) {
            residuos.push(numero % 2);
            numero = numero / 2;
        }

        String binario = "";
        while (!residuos.isEmpty()) {
            binario = binario + residuos.pop();
        }
        return binario;
    }

    public void run() {
        System.out.println("\n=== Ejercicio 3.05: Conversión decimal a binario ===");

        System.out.println("13 -> " + aBinario(13));
        System.out.println("8 -> " + aBinario(8));
        System.out.println("0 -> " + aBinario(0));
        // Caso adicional
        System.out.println("25 -> " + aBinario(25));
    }
}