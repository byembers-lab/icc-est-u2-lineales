package stacks;

import java.util.Stack;
import models.Person;

public class StacksEjemplos {

    public StacksEjemplos() {
        runEjemplo1();
        runEjemplo2();
        runEjemplo3();
        runEjemplo4();
    }

    private void runEjemplo1() {
        System.out.println("E1 - Stack con arreglo");

        int[] stack = new int[5];
        int size = 0;
        stack[size++] = 10;
        stack[size++] = 20;
        stack[size++] = 30;

        // stack
        System.out.println("Top: " + stack[size - 1]);

        // pop
        int value = stack[--size];

        System.out.println("saque -> " + value);
        System.out.println("new top -> " + stack[size - 1]);
        System.out.println("tamanio -> " + size);
        System.out.println("tamanio -> " + stack.length);
    }

    private void runEjemplo2() {
        System.out.println("\nE2 -> Stack");

        Stack<Integer> stack = new Stack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        System.out.println("Tamanio\t" + stack.size());
        System.out.println("Tope\t" + stack.peek());
        System.out.println("Tamanio\t" + stack.size());
        System.out.println("Tope\t" + stack.pop());
        System.out.println("Tamanio\t" + stack.size());
        System.out.println("Pila\t" + stack);
    }

    private void runEjemplo3() {
        System.out.println("\nE3 -> Stack");

        Stack<Person> stack = new Stack<>();
        stack.push(new Person(1, "Juan", 20));
        stack.push(new Person(2, "Maria", 22));
        stack.push(new Person(3, "Ana", 24));
        stack.push(new Person(4, "Pedro", 25));
        stack.push(new Person(5, "Juan", 30));

        System.out.println("Pila\t" + stack);
        Person p = stack.pop();
        stack.pop();
        System.out.println(stack.pop());
        Person p2 = stack.peek();
        stack.push(p);
        System.out.println("Tamanio\t" + stack.size());
    }

    private void runEjemplo4() {
        // (a+b) -> True
        // (a+b} -> False
        // [a+b) -> False
        // {(a) + (a+b)} -> True
        // {(a) + (a+b)] -> False
        // ([a] + {a+b}) -> True
        // ([a+{a+b}) - > False
        System.out.println("\nE4 -> Validador");
        String texto = "()[]{}";
        System.out.println(texto + " -> " + esBalanceado(texto));
    }

    private boolean esBalanceado(String texto) {
        Stack<Character> stack = new Stack<>();

        for (char c : texto.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            }

            else if (c == ')' || c == ']' || c == '}') {
                if (stack.isEmpty()) {
                    return false;
                }

                char u = stack.pop();

                if ((c == ')' && u != '(') ||
                    (c == ']' && u != '[') ||
                    (c == '}' && u != '{')) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }
}
