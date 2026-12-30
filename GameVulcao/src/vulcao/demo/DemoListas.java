package vulcao.demo;

import java.util.ConcurrentModificationException;
import java.util.Iterator;

import vulcao.estruturas.DoubleLinkedOrderedList;
import vulcao.estruturas.DoubleLinkedUnorderedList;
import vulcao.estruturas.ElementNotFoundException;
import vulcao.estruturas.EmptyCollectionException;

/**
 * Demonstra a utilização das listas e verifica os resultados.
 * Cada linha mostra OK ou FALHOU; no fim aparece o número de falhas.
 */
public class DemoListas {

    private static final Verificador V = new Verificador();

    /** Classe só com métodos estáticos. */
    private DemoListas() {
    }

    /**
     * Executa a demonstração.
     *
     * @param args não usado
     */
    public static void main(String[] args) {
        demoOrdenada();
        demoNaoOrdenada();
        demoRemocoes();
        demoErros();
        demoIterador();
        V.terminar();
    }

    private static void demoOrdenada() {
        System.out.println("-- Lista ordenada");
        DoubleLinkedOrderedList<Integer> lista = new DoubleLinkedOrderedList<>();
        lista.add(5);
        lista.add(1);
        lista.add(9);
        lista.add(5);
        lista.add(3);
        V.verificar("fica por ordem", "[1, 3, 5, 5, 9]", lista.toString());
        V.verificar("ligações para trás", "[9, 5, 5, 3, 1]", lista.toStringReverse());
        V.verificar("tamanho", 5, lista.size());

        DoubleLinkedOrderedList<Tarefa> tarefas = new DoubleLinkedOrderedList<>();
        tarefas.add(new Tarefa("a", 2));
        tarefas.add(new Tarefa("b", 1));
        tarefas.add(new Tarefa("c", 2));
        V.verificar("empates por ordem de chegada", "[b, a, c]", tarefas.toString());
    }

    private static void demoNaoOrdenada() {
        System.out.println("-- Lista não ordenada");
        DoubleLinkedUnorderedList<String> lista = new DoubleLinkedUnorderedList<>();
        lista.addToRear("Vila");
        lista.addToFront("Praia");
        lista.addAfter("Floresta", "Praia");
        lista.addAfter("Caverna", "Vila");
        V.verificar("inserções", "[Praia, Floresta, Vila, Caverna]", lista.toString());
        V.verificar("ligações para trás", "[Caverna, Vila, Floresta, Praia]", lista.toStringReverse());
        V.verificar("contains", true, lista.contains("Vila"));

        Object[] copia = lista.toArray();
        copia[0] = "outro";
        V.verificar("toArray tem todos os elementos", 4, copia.length);
        V.verificar("toArray é uma cópia", "Praia", lista.first());
    }

    private static void demoRemocoes() {
        System.out.println("-- Remoções");
        DoubleLinkedUnorderedList<Integer> lista = new DoubleLinkedUnorderedList<>();
        for (int i = 1; i <= 5; i++) {
            lista.addToRear(i);
        }
        V.verificar("remove do meio", 3, lista.remove(3));
        V.verificar("removeFirst", 1, lista.removeFirst());
        V.verificar("removeLast", 5, lista.removeLast());
        V.verificar("restam", "[2, 4]", lista.toString());
        V.verificar("ligações para trás", "[4, 2]", lista.toStringReverse());
        lista.remove(2);
        lista.remove(4);
        V.verificar("fica vazia", true, lista.isEmpty());
        lista.addToRear(7);
        V.verificar("volta a aceitar elementos", "[7]", lista.toStringReverse());
    }

    private static void demoErros() {
        System.out.println("-- Erros");
        DoubleLinkedUnorderedList<Integer> lista = new DoubleLinkedUnorderedList<>();
        boolean lancou = false;
        try {
            lista.removeFirst();
        } catch (EmptyCollectionException e) {
            lancou = true;
        }
        V.verificar("remover de lista vazia", true, lancou);

        lista.addToRear(1);
        lancou = false;
        try {
            lista.remove(2);
        } catch (ElementNotFoundException e) {
            lancou = true;
        }
        V.verificar("remover elemento inexistente", true, lancou);
    }

    private static void demoIterador() {
        System.out.println("-- Iterador");
        DoubleLinkedOrderedList<Integer> lista = new DoubleLinkedOrderedList<>();
        lista.add(1);
        lista.add(2);
        lista.add(3);
        int soma = 0;
        for (int n : lista) {
            soma += n;
        }
        V.verificar("percorre todos", 6, soma);

        Iterator<Integer> it = lista.iterator();
        it.next();
        lista.add(4);
        V.verificar("deteta adição", true, detetaModificacao(it));

        it = lista.iterator();
        it.next();
        lista.remove(2);
        V.verificar("deteta remoção", true, detetaModificacao(it));

        it = lista.iterator();
        lista.contains(1);
        V.verificar("consultar não conta como modificação", false, detetaModificacao(it));
    }

    private static boolean detetaModificacao(Iterator<Integer> it) {
        try {
            it.next();
            return false;
        } catch (ConcurrentModificationException e) {
            return true;
        }
    }

    /** Elemento com prioridade, para demonstrar empates. */
    private static class Tarefa implements Comparable<Tarefa> {

        private final String nome;
        private final int prioridade;

        Tarefa(String nome, int prioridade) {
            this.nome = nome;
            this.prioridade = prioridade;
        }

        @Override
        public int compareTo(Tarefa outra) {
            return Integer.compare(prioridade, outra.prioridade);
        }

        @Override
        public String toString() {
            return nome;
        }
    }
}
