package vulcao.jogo;

import vulcao.estruturas.DoubleLinkedUnorderedList;
import vulcao.modelo.Local;

import java.util.Iterator;

/**
 * Cálculo de rotas e consultas derivadas do mapa (enunciado, p. 5; CAP15 §15.5).
 *
 * <p>O caminho de menor custo usa o Dijkstra já implementado na rede da Fase A
 * ({@link vulcao.estruturas.Network#shortestPathWeight} e
 * {@link vulcao.estruturas.Network#iteratorShortestPath}). Como o {@link MapaIlha}
 * espelha cada alteração de caminho na rede, estas chamadas refletem sempre o estado
 * atual do mapa.</p>
 */
public class CalculadoraRotas {

    private final MapaIlha mapa;

    public CalculadoraRotas(MapaIlha mapa) {
        this.mapa = mapa;
    }

    /**
     * Caminho de menor custo entre dois locais.
     *
     * @param origem  local de origem
     * @param destino local de destino
     * @return lista de locais do caminho (vazia se não houver)
     */
    public DoubleLinkedUnorderedList<Local> melhorCaminho(Local origem, Local destino) {
        DoubleLinkedUnorderedList<Local> caminho = new DoubleLinkedUnorderedList<>();
        Iterator<Local> it = mapa.melhorCaminho(origem, destino);
        while (it.hasNext()) {
            caminho.addToRear(it.next());
        }
        return caminho;
    }

    /**
     * Custo do caminho de menor custo entre dois locais.
     *
     * @param origem  local de origem
     * @param destino local de destino
     * @return custo, ou {@link Double#POSITIVE_INFINITY} se não houver
     */
    public double custoMelhorCaminho(Local origem, Local destino) {
        return mapa.custoMelhorCaminho(origem, destino);
    }

    /**
     * Próximo local a seguir no caminho de menor custo entre dois locais.
     *
     * @param origem  local de origem
     * @param destino local de destino
     * @return próximo local, ou null se não houver caminho ou já estiver no destino
     */
    public Local proximoPasso(Local origem, Local destino) {
        if (origem.equals(destino)) {
            return null;
        }
        Iterator<Local> it = mapa.melhorCaminho(origem, destino);
        if (!it.hasNext()) {
            return null;
        }
        Local primeiro = it.next(); // origem
        return it.hasNext() ? it.next() : null;
    }
}