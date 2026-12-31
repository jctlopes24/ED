package vulcao.jogo;

import vulcao.estruturas.PriorityQueue;
import vulcao.modelo.Local;
import vulcao.modelo.Sobrevivente;

import java.util.Iterator;

/**
 * Índice dos sobreviventes disponíveis, ordenado por urgência (enunciado, p. 5; Aula 11).
 *
 * <p>Usa uma {@link PriorityQueue} (min-heap) com prioridade = turno-limite
 * ({@link Sobrevivente#getTurnoLimite()}). O mais urgente é o de menor turno-limite,
 * logo {@code findMin()} devolve-o em O(1). A PQ é reconstruída quando um kit médico
 * altera a urgência de um sobrevivente (o turno-limite muda e a PQ não suporta
 * alteração de prioridade in-place).</p>
 */
public class IndiceSobreviventes {

    private final PriorityQueue<Sobrevivente> pq;
    private final MapaIlha mapa;

    public IndiceSobreviventes(MapaIlha mapa) {
        this.mapa = mapa;
        this.pq = new PriorityQueue<>();
        reconstruir();
    }

    /**
     * Reconstrói a PQ a partir dos sobreviventes disponíveis no mapa.
     * Chamada na construção e após um kit médico.
     *
     * @param turnosConcluidos turnos já concluídos
     */
    public void reconstruir(int turnosConcluidos) {
        // limpar a PQ atual
        while (!pq.isEmpty()) {
            pq.removeNext();
        }
        Iterator<Local> it = mapa.getRede().iteratorBFS(mapa.getPartida());
        while (it.hasNext()) {
            Local local = it.next();
            for (Sobrevivente s : local.getSobreviventes()) {
                if (s.estaDisponivel(turnosConcluidos)) {
                    pq.addElement(s, s.getTurnoLimite());
                }
            }
        }
    }

    /**
     * Versão sem argumento: assume turnosConcluidos = 0 (usada na construção).
     */
    public void reconstruir() {
        reconstruir(0);
    }

    /**
     * Sobrevivente mais urgente, ou null se não houver nenhum disponível.
     *
     * @return o sobrevivente mais urgente
     */
    public Sobrevivente maisUrgente() {
        return pq.isEmpty() ? null : pq.findMin().getElement();
    }

    /**
     * Retira o sobrevivente mais urgente (após resgate ou perda).
     *
     * @return o sobrevivente retirado, ou null se vazio
     */
    public Sobrevivente retirarMaisUrgente() {
        return pq.isEmpty() ? null : pq.removeNext();
    }

    /**
     * Remove da PQ os sobreviventes que já perderam a disponibilidade
     * (turno-limite <= turnosConcluidos). Como a PQ está ordenada por turno-limite,
     * os perdidos estão no topo.
     *
     * @param turnosConcluidos turnos já concluídos
     */
    public void removerPerdidos(int turnosConcluidos) {
        while (!pq.isEmpty() && pq.findMin().getElement().getTurnoLimite() <= turnosConcluidos) {
            pq.removeNext();
        }
    }

    public boolean isEmpty() { return pq.isEmpty(); }
    public int size() { return pq.size(); }
}