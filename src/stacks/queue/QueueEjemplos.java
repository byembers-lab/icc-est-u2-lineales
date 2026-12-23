package stacks.queue;

import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.Deque;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

import models.Person;

public class QueueEjemplos {
    public QueueEjemplos(){
        runEjemplo1();
        runEjemplo2();
        runEjemplo3();
        runEjemplo4();
    }

    //CREACION DE COLAS
    public void  runEjemplo1(){
        //cola tipo linkedlist
        Queue<Integer>colaLinkedList = new LinkedList<>();
        
        //cola tipo array
        Queue<Integer> colaArrayDeque = new ArrayDeque<>();

        //offer -> agregar o encola item
        colaLinkedList.offer(10);
        colaLinkedList.offer(20);
        colaLinkedList.offer(30);

        colaArrayDeque.offer(10);
        colaArrayDeque.offer(20);
        colaArrayDeque.offer(30);


        colaLinkedList.poll();//pop()
        colaArrayDeque.poll();
        
        System.out.println();
        System.out.println(colaLinkedList.peek());
        System.out.println(colaArrayDeque.peek());

    }

    public void runEjemplo2(){
        Deque<Integer> colaArrayDeque = new ArrayDeque<>();
        colaArrayDeque.offerLast(8);
        colaArrayDeque.pop();
    }

    public void runEjemplo3(){
        Queue<Integer>colaFifo = new ArrayDeque<>();
        Queue<Integer> colaPriority = new PriorityQueue<>();

        for (int n : new int [] {8, 2, 5}) {
            colaFifo.offer(n);
            colaPriority.offer(n);
        }

        //sacar todos los items de las colar hasta que sena vacias
        while(!colaFifo.isEmpty()){
            System.out.print(colaFifo.poll() + " - ");
        }
        System.out.println();
        while (!colaPriority.isEmpty()) {
            System.out.print(colaPriority.poll() + " - ");
        }
        System.out.println();

    }

    public void runEjemplo4(){
        Queue<Person>colaFifo = new ArrayDeque<>();
        Queue<Person> colaPriority = new PriorityQueue<>(
            Comparator.comparingInt(Person::age)
            .thenComparing(Person::name).reversed());
        Person [] personas = {
            new Person(1, "Carlos", 25),
            new Person(2, "Ana", 18),
            new Person(3, "David", 21),
            new Person(4, "Juan", 25)
        };

        for (Person person : personas) {
            colaFifo.offer(person);
            colaPriority.offer(person);
        }

        //sacar todos los items de las colar hasta que sena vacias
        System.out.println("\nFIFO:");
        while(!colaFifo.isEmpty()){
            System.out.println(colaFifo.poll() + " - ");
        }
        System.out.println("\nPriority");
        while (!colaPriority.isEmpty()) {
            System.out.println(colaPriority.poll() + " - ");
        }
        System.out.println();
    }
}
