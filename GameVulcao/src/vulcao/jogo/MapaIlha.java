package vulcao.jogo;

import java.util.Iterator;
import vulcao.estruturas.DoubleLinkedUnorderedList;
import vulcao.estruturas.Network;
import vulcao.estruturas.UnorderedListADT;
import vulcao.modelo.Caminho;
import vulcao.modelo.Local;

/**
 * Mapa da ilha (enunciado, p. 1; tarefa 7).
 *
 * <p>Envolve uma {@link Network} de {@link Local} (grafo ponderado não-dirigido da
 * Fase A) e mantém a lista de {@link Caminho} e a lista de {@link Local} existentes
 * no mapa (incluindo os que ainda não estão ligados por caminhos). Sempre que um
 * caminho é alterado, a rede é atualizada (peso = custo atual; bloqueado = aresta
 * removida), pelo que {@link Network#shortestPathWeight} e
 * {@link Network#iteratorShortestPath} refletem sempre o estado atual do mapa.</p>
 *
 * <p>A lista de locais existe porque o {@code Graph} da Fase A não implementa
 * {@code Iterable} e o {@code iteratorBFS} só visita a componente conexa da partida;
 * sem esta lista, um local ainda não ligado (como a extração antes de existir um
 * caminho que lá chegue) não seria reconhecido por {@link #contemLocal(Local)}.</p>
 */
public class MapaIlha {

    private final Network<Local> rede;
    private final UnorderedListADT<Caminho> caminhos;
    private final UnorderedListADT<Local> locais;
    private final Local partida;
    private final Local extracao;

    /**
     * Cria um mapa com partida e extração.
     *
     * @param partida  local de partida
     * @param extracao local de extração
     * @throws IllegalArgumentException se algum for nulo
     */
    public MapaIlha(Local partida, Local extracao) {
        if (partida == null || extracao == null) {
            throw new IllegalArgumentException("Partida e extração são obrigatórias.");
        }
        this.rede = new Network<>();
        this.caminhos = new DoubleLinkedUnorderedList<>();
        this.locais = new DoubleLinkedUnorderedList<>();
        this.partida = partida;
        this.extracao = extracao;
        rede.addVertex(partida);
        locais.addToRear(partida);
        if (!extracao.equals(partida)) {
            rede.addVertex(extracao);
            locais.addToRear(extracao);
        }
    }

    /**
     * Local de partida.
     *
     * @return local de partida
     */
    public Local getPartida() { return partida; }

    /**
     * Local de extração.
     *
     * @return local de extração
     */
    public Local getExtracao() { return extracao; }

    /**
     * Rede do mapa (grafo ponderado não-dirigido).
     *
     * @return rede do mapa
     */
    public Network<Local> getRede() { return rede; }

    /**
     * Caminhos existentes no mapa.
     *
     * @return lista de caminhos
     */
    public UnorderedListADT<Caminho> getCaminhos() { return caminhos; }

    /**
     * Locais existentes no mapa (incluindo os ainda não ligados por caminhos).
     *
     * @return lista de locais
     */
    public UnorderedListADT<Local> getLocais() { return locais; }

    /**
     * Acrescenta um local ao mapa (se ainda não existir).
     *
     * @param local local a acrescentar
     * @throws IllegalArgumentException se o local for nulo
     */
    public void adicionarLocal(Local local) {
        if (local == null) {
            throw new IllegalArgumentException("O local é obrigatório.");
        }
        if (!contemLocal(local)) {
            rede.addVertex(local);
            locais.addToRear(local);
        }
    }

    /**
     * Indica se o local já existe no mapa.
     *
     * @param local local a procurar
     * @return true se existir
     */
    public boolean contemLocal(Local local) {
        return locais.contains(local);
    }

    /**
     * Acrescenta um caminho bidirecional entre dois locais.
     *
     * @param origem  um extremo
     * @param destino o outro extremo
     * @param custo   custo inicial (maior que zero)
     * @return o caminho criado
     * @throws IllegalArgumentException se os locais não existirem, forem iguais,
     *                                  ou se já existir um caminho entre eles
     */
    public Caminho adicionarCaminho(Local origem, Local destino, int custo) {
        if (!contemLocal(origem) || !contemLocal(destino)) {
            throw new IllegalArgumentException("Os dois locais têm de existir no mapa.");
        }
        if (procurarCaminho(origem, destino) != null) {
            throw new IllegalArgumentException("Já existe um caminho entre esses locais.");
        }
        Caminho c = new Caminho(origem, destino, custo);
        caminhos.addToRear(c);
        rede.addEdge(origem, destino, custo);
        return c;
    }

    /**
     * Procura o caminho que liga dois locais, em qualquer sentido.
     *
     * @param a um local
     * @param b outro local
     * @return o caminho, ou null se não existir
     */
    public Caminho procurarCaminho(Local a, Local b) {
        Iterator<Caminho> it = caminhos.iterator();
        while (it.hasNext()) {
            Caminho c = it.next();
            if (c.liga(a, b)) {
                return c;
            }
        }
        return null;
    }

    /**
     * Bloqueia um caminho permanentemente e remove a aresta da rede.
     *
     * @param origem  um extremo
     * @param destino o outro extremo
     * @return true se o caminho existia e foi bloqueado; false se não existia
     */
    public boolean bloquearCaminho(Local origem, Local destino) {
        Caminho c = procurarCaminho(origem, destino);
        if (c == null || c.isBloqueado()) {
            return false;
        }
        c.bloquear();
        rede.removeEdge(origem, destino);
        return true;
    }

    /**
     * Aumenta o custo de um caminho numa percentagem e atualiza a rede.
     *
     * @param origem      um extremo
     * @param destino     o outro extremo
     * @param percentagem aumento em percentagem (maior que zero)
     * @return true se o caminho existia e não estava bloqueado; false caso contrário
     */
    public boolean aumentarCusto(Local origem, Local destino, int percentagem) {
        Caminho c = procurarCaminho(origem, destino);
        if (c == null || c.isBloqueado()) {
            return false;
        }
        c.aumentarCusto(percentagem);
        rede.addEdge(origem, destino, c.getCustoAtual());
        return true;
    }

    /**
     * Cria um novo caminho entre dois locais que antes não estavam ligados.
     *
     * @param origem  um extremo
     * @param destino o outro extremo
     * @param custo   custo do novo caminho (maior que zero)
     * @return o caminho criado, ou null se já existia um caminho entre eles
     * @throws IllegalArgumentException se os locais não existirem
     */
    public Caminho criarCaminho(Local origem, Local destino, int custo) {
        if (!contemLocal(origem) || !contemLocal(destino)) {
            throw new IllegalArgumentException("Os dois locais têm de existir no mapa.");
        }
        if (procurarCaminho(origem, destino) != null) {
            return null; // já existe: evento ignorado (enunciado, p. 3)
        }
        Caminho c = new Caminho(origem, destino, custo);
        caminhos.addToRear(c);
        rede.addEdge(origem, destino, custo);
        return c;
    }

    /**
     * Custo atual do caminho entre dois locais, ou infinito se não existir/bloqueado.
     *
     * @param a um local
     * @param b outro local
     * @return custo atual, ou {@link Double#POSITIVE_INFINITY}
     */
    public double custoAtual(Local a, Local b) {
        return rede.getEdgeWeight(a, b);
    }

    /**
     * Locais adjacentes a um local (com caminho não bloqueado).
     *
     * @param local local de origem
     * @return iterador dos locais adjacentes
     */
    public Iterator<Local> adjacentes(Local local) {
        DoubleLinkedUnorderedList<Local> result = new DoubleLinkedUnorderedList<>();
        Iterator<Caminho> it = caminhos.iterator();
        while (it.hasNext()) {
            Caminho c = it.next();
            if (c.isBloqueado()) {
                continue;
            }
            if (c.getOrigem().equals(local)) {
                result.addToRear(c.getDestino());
            } else if (c.getDestino().equals(local)) {
                result.addToRear(c.getOrigem());
            }
        }
        return result.iterator();
    }

    /**
     * Caminho de menor custo entre dois locais (Dijkstra da rede).
     *
     * @param origem  local de origem
     * @param destino local de destino
     * @return iterador do caminho (vazio se não houver)
     */
    public Iterator<Local> melhorCaminho(Local origem, Local destino) {
        return rede.iteratorShortestPath(origem, destino);
    }

    /**
     * Custo do caminho de menor custo entre dois locais.
     *
     * @param origem  local de origem
     * @param destino local de destino
     * @return custo, ou {@link Double#POSITIVE_INFINITY} se não houver
     */
    public double custoMelhorCaminho(Local origem, Local destino) {
        return rede.shortestPathWeight(origem, destino);
    }

    @Override
    public String toString() {
        return "MapaIlha{partida=" + partida + ", extracao=" + extracao
                + ", locais=" + rede.size() + ", caminhos=" + caminhos.size() + "}";
    }
}