package semester2026_2.DataStructures1.JavaExercises;
public class LinkedList<E> {

    // Classe interna que representa cada nó da lista
    private class Node {
        E dado;
        Node next = null;

        Node(E dado) {
            this.dado = dado;
        }
    }

    // Atributos de controle da lista (encapsulados como private)
    private Node head;
    private Node tail;

    // addFirst(e)
    public void addFirst(E dado) {
        Node novoNode = new Node(dado); // Está criando o novo node, flutuante.
        novoNode.next = head; // O ponteiro dele é pra o da primeira posição de agora
        head = novoNode; // Ele se torna o novo começo

        if (tail == null) { // Se a lista está vazia, então o novo node tbm é o último
            tail = novoNode;
        }
    }

    // addLast(e)
    public void addLast(E dado) {
        Node novoNode = new Node(dado); // obj novo, flutuante
        if (head == null) { // Se a lista está vazia, então o novo node tbm é o primeiro
            head = novoNode;
            tail = novoNode;
        } else {
            tail.next = novoNode; // Ele é apontado pelo ultimo
            tail = novoNode; // Ele vira o ultimo
        }
    }

    // removeFirst()
    public void removeFirst() {
        if (head != null) {
            head = head.next;
            //Se ao remover a cabeça a lista ficou vazia,
            // o ponteiro tail também deve ser atualizado para null.
            if (head == null) {
                tail = null;
            }
        }
    }

    // removeLast()
    public void removeLast() {
        if (head == null) {
            return; // Lista vazia, nada a remover
        }

        // Correção: Trata o caso especial em que a lista possui apenas 1 elemento
        if (head == tail) {
            head = null;
            tail = null;
            return;
        }

        // Correção do laço: Avança aux até encontrar o penúltimo nó (cujo aux.next é o tail)
        Node aux = head;
        while (aux.next != tail) {
            aux = aux.next; // Avança o ponteiro (no código original faltava o avanço, gerando loop infinito)
        }

        aux.next = null; // O penúltimo aponta para null
        tail = aux;      // O penúltimo se torna o novo tail
    }

    // getFirst()
    public E getFirst() {
        if (head == null) {
            return null; // Retorna null se a lista estiver vazia para evitar NullPointerException
        }
        return head.dado;
    }

    // getLast()
    public E getLast() {
        if (tail == null) {
            return null; // Retorna null se a lista estiver vazia para evitar NullPointerException
        }
        return tail.dado;
    }
}