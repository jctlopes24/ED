package vulcao.jogo;

import vulcao.estruturas.PriorityQueue;
import vulcao.modelo.Local;

/**
 * Índice dos locais já visitados, ordenado pelo custo do caminho de menor custo
 * até à extração, calculado no momento em que o local é visitado (enunciado, p. 5).
 *
 * <p>Usa uma {@link PriorityQueue} com prioridade = custo (inteiro) do caminho
 * mínimo à extração. O local mais próximo é {@code findMin()} em O(1). Locais sem
 * rota conhecida no momento da visita não entram no índice.</p>
 */
public class IndiceVisitados {

    private final PriorityQueue<Local> pq;
    private final MapaIlha mapa;

    public IndiceVisitados(MapaIlha mapa) {
        this.mapa = mapa;
        this.pq = new PriorityQueue<>();
    }

    /**
     * Regista um local visitado, calculando o custo do caminho mínimo até à extração
     * neste momento. Se não houver rota, o local não entra no índice.
     *
     * @param local local visitado
     */
    public void registarVisita(Local local) {
        double custo = mapa.custoMelhorCaminho(local, mapa.getExtracao());
        if (custo < Double.POSITIVE_INFINITY) {
            pq.addElement(local, (int) Math.round(custo));
        }
    }

    /**
     * Local visitado mais próximo da extração, ou null se não houver.
     *
     * @return o local mais próximo
     */
    public Local maisProximoDaExtracao() {
        return pq.isEmpty() ? null : pq.findMin().getElement();
    }

    /**
     * Custo do caminho mínimo à extração do local mais próximo, ou infinito se vazio.
     *
     * @return custo, ou {@link Double#POSITIVE_INFINITY}
     */
    public double custoMaisProximo() {
        return pq.isEmpty() ? Double.POSITIVE_INFINITY : pq.findMin().getPriority();
    }

    public boolean isEmpty() { return pq.isEmpty(); }
    public int size() { return pq.size(); }
}