package vulcao.modelo;

/**
 * Um evento de perigo agendado para um turno. Afeta sempre um caminho entre dois locais
 * já existentes, identificados pelo seu id (tal como vêm no JSON do mapa).
 *
 * <p>A ordem natural é pelo turno. Numa lista ordenada, eventos do mesmo turno ficam pela ordem
 * em que foram inseridos (a inserção é estável), o que preserva a sequência do ficheiro.</p>
 */
public class EventoPerigo implements Comparable<EventoPerigo> {

    private final int turno;
    private final TipoEvento tipo;
    private final String origemId;
    private final String destinoId;
    private final int percentagem;
    private final int custo;

    private EventoPerigo(int turno, TipoEvento tipo, String origemId, String destinoId,
                        int percentagem, int custo) {
        if (turno < 1) {
            throw new IllegalArgumentException("O turno de um evento tem de ser pelo menos 1.");
        }
        if (origemId == null || origemId.trim().isEmpty()
                || destinoId == null || destinoId.trim().isEmpty()) {
            throw new IllegalArgumentException("Os locais de origem e destino do evento são obrigatórios.");
        }
        this.turno = turno;
        this.tipo = tipo;
        this.origemId = origemId;
        this.destinoId = destinoId;
        this.percentagem = percentagem;
        this.custo = custo;
    }

    /**
     * Cria um evento que bloqueia um caminho.
     *
     * @param turno     turno em que ocorre (pelo menos 1)
     * @param origemId  id de um extremo do caminho
     * @param destinoId id do outro extremo
     * @return o evento
     */
    public static EventoPerigo bloquear(int turno, String origemId, String destinoId) {
        return new EventoPerigo(turno, TipoEvento.BLOQUEAR, origemId, destinoId, 0, 0);
    }

    /**
     * Cria um evento que aumenta o custo de um caminho.
     *
     * @param turno       turno em que ocorre (pelo menos 1)
     * @param origemId    id de um extremo do caminho
     * @param destinoId   id do outro extremo
     * @param percentagem aumento em percentagem (maior que zero)
     * @return o evento
     * @throws IllegalArgumentException se a percentagem não for positiva
     */
    public static EventoPerigo aumentarCusto(int turno, String origemId, String destinoId, int percentagem) {
        if (percentagem <= 0) {
            throw new IllegalArgumentException("A percentagem de aumento tem de ser positiva.");
        }
        return new EventoPerigo(turno, TipoEvento.AUMENTAR_CUSTO, origemId, destinoId, percentagem, 0);
    }

    /**
     * Cria um evento que abre um novo caminho.
     *
     * @param turno     turno em que ocorre (pelo menos 1)
     * @param origemId  id de um extremo do novo caminho
     * @param destinoId id do outro extremo
     * @param custo     custo do novo caminho (maior que zero)
     * @return o evento
     * @throws IllegalArgumentException se o custo não for positivo
     */
    public static EventoPerigo criarCaminho(int turno, String origemId, String destinoId, int custo) {
        if (custo <= 0) {
            throw new IllegalArgumentException("O custo do novo caminho tem de ser maior que zero.");
        }
        return new EventoPerigo(turno, TipoEvento.CRIAR_CAMINHO, origemId, destinoId, 0, custo);
    }

    /**
     * Turno em que o evento ocorre.
     *
     * @return turno em que o evento ocorre
     */
    public int getTurno() {
        return turno;
    }

    /**
     * Tipo de efeito.
     *
     * @return tipo de efeito
     */
    public TipoEvento getTipo() {
        return tipo;
    }

    /**
     * Id de um extremo do caminho afetado.
     *
     * @return id de um extremo do caminho afetado
     */
    public String getOrigemId() {
        return origemId;
    }

    /**
     * Id do outro extremo do caminho afetado.
     *
     * @return id do outro extremo do caminho afetado
     */
    public String getDestinoId() {
        return destinoId;
    }

    /**
     * Percentagem de aumento (só em AUMENTAR_CUSTO; 0 nos outros tipos).
     *
     * @return percentagem de aumento (só em AUMENTAR_CUSTO; 0 nos outros tipos)
     */
    public int getPercentagem() {
        return percentagem;
    }

    /**
     * Custo do novo caminho (só em CRIAR_CAMINHO; 0 nos outros tipos).
     *
     * @return custo do novo caminho (só em CRIAR_CAMINHO; 0 nos outros tipos)
     */
    public int getCusto() {
        return custo;
    }

    @Override
    public int compareTo(EventoPerigo outro) {
        return Integer.compare(turno, outro.turno);
    }

    @Override
    public String toString() {
        String detalhe = (tipo == TipoEvento.AUMENTAR_CUSTO) ? " +" + percentagem + "%"
                : (tipo == TipoEvento.CRIAR_CAMINHO) ? " custo " + custo : "";
        return "T" + turno + " " + tipo + " " + origemId + "-" + destinoId + detalhe;
    }
}