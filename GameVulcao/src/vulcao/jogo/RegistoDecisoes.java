package vulcao.jogo;

import vulcao.estruturas.LinkedQueue;

import java.util.Iterator;

/**
 * Registo cronológico das decisões da partida (enunciado, p. 5; Aula 5).
 *
 * <p>Usa uma fila ({@link LinkedQueue}) porque o registo é uma sequência FIFO:
 * acrescenta-se sempre no fim (ordem cronológica) e lê-se do início para o fim
 * para gerar o relatório final. A fila é {@code Iterable}, pelo que a leitura
 * não é destrutiva.</p>
 */
public class RegistoDecisoes implements Iterable<Decisao> {

    private final LinkedQueue<Decisao> decisoes;

    public RegistoDecisoes() {
        this.decisoes = new LinkedQueue<>();
    }

    /**
     * Acrescenta uma decisão ao fim do registo.
     *
     * @param decisao decisão a registar
     */
    public void registar(Decisao decisao) {
        decisoes.enqueue(decisao);
    }

    /**
     * Número de decisões registadas.
     *
     * @return número de decisões
     */
    public int size() {
        return decisoes.size();
    }

    /**
     * True se não há decisões registadas.
     *
     * @return true se vazio
     */
    public boolean isEmpty() {
        return decisoes.isEmpty();
    }

    @Override
    public Iterator<Decisao> iterator() {
        return decisoes.iterator();
    }

    @Override
    public String toString() {
        return decisoes.toString();
    }
}