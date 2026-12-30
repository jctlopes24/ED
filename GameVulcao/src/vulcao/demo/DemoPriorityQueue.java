package vulcao.demo;

import vulcao.estruturas.EmptyCollectionException;
import vulcao.estruturas.PriorityQueue;

/** Demonstração da fila de prioridade (FP11, exercício 2). */
public class DemoPriorityQueue {

    private static final Verificador V = new Verificador();

    private DemoPriorityQueue() {
    }

    public static void main(String[] args) {
        System.out.println("-- Prioridades e empates");
        PriorityQueue<String> fila = new PriorityQueue<>();
        fila.addElement("Ana", 8);
        fila.addElement("Rui", 3);
        fila.addElement("Eva", 5);
        fila.addElement("Ivo", 3);
        fila.addElement("Lia", 3);
        V.verificar("tamanho", 5, fila.size());
        V.verificar("1.º", "Rui", fila.removeNext());
        V.verificar("2.º (empate, chegou depois)", "Ivo", fila.removeNext());
        V.verificar("3.º (empate, chegou depois)", "Lia", fila.removeNext());
        V.verificar("4.º", "Eva", fila.removeNext());
        V.verificar("5.º", "Ana", fila.removeNext());
        V.verificar("fica vazia", true, fila.isEmpty());

        System.out.println("-- Fila vazia");
        boolean lancou = false;
        try {
            fila.removeNext();
        } catch (EmptyCollectionException e) {
            lancou = true;
        }
        V.verificar("removeNext lança exceção", true, lancou);

        System.out.println("-- Mais elementos do que a capacidade inicial");
        for (int i = 0; i < 200; i++) {
            fila.addElement(String.valueOf(i), i % 4);
        }
        int erros = 0;
        for (int prioridade = 0; prioridade < 4; prioridade++) {
            for (int i = prioridade; i < 200; i += 4) {
                if (!String.valueOf(i).equals(fila.removeNext())) {
                    erros++;
                }
            }
        }
        V.verificar("erros de ordem em 200 elementos", 0, erros);
        V.terminar();
    }
}