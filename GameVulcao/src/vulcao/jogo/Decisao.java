package vulcao.jogo;

/**
 * Registo de uma decisão tomada ao longo da partida (enunciado, p. 5).
 * Guarda o turno, a ação escolhida, uma descrição legível, o tempo restante
 * depois de a ação ser executada e se a ação foi executada ou recusada.
 */
public class Decisao {

    private final int turno;
    private final AcaoJogador acao;
    private final String descricao;
    private final int tempoRestanteDepois;
    private final boolean executada;

    /**
     * Cria uma decisão.
     *
     * @param turno               turno em que foi tomada
     * @param acao                ação escolhida
     * @param descricao           descrição legível (ex.: "Mover: Praia -> Vila")
     * @param tempoRestanteDepois tempo restante após a ação
     * @param executada           true se a ação foi executada; false se foi recusada
     */
    public Decisao(int turno, AcaoJogador acao, String descricao,
                   int tempoRestanteDepois, boolean executada) {
        this.turno = turno;
        this.acao = acao;
        this.descricao = (descricao == null) ? "" : descricao;
        this.tempoRestanteDepois = tempoRestanteDepois;
        this.executada = executada;
    }

    public int getTurno() { return turno; }
    public AcaoJogador getAcao() { return acao; }
    public String getDescricao() { return descricao; }
    public int getTempoRestanteDepois() { return tempoRestanteDepois; }
    public boolean isExecutada() { return executada; }

    @Override
    public String toString() {
        return "T" + turno + " [" + acao + "] " + descricao
                + (executada ? "" : " (recusada)")
                + " | tempo=" + tempoRestanteDepois;
    }
}