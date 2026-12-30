package vulcao.modelo;

/**
 * Tipos de recurso que o jogador pode apanhar e usar.
 *
 * O efeito de cada tipo (tempo devolvido, percentagem de redução, turnos de urgência)
 * é definido nas regras do jogo. O valor de pontuação de um recurso não utilizado
 * é o indicado aqui e, tal como o enunciado pede, tem de ser documentado pelo grupo.
 * Os valores são provisórios.
 */
public enum TipoRecurso {

    /** Devolve tempo ao jogador. */
    AGUA("Água", 2),

    /** Aumenta a urgência de um sobrevivente disponível no local atual. */
    KIT_MEDICO("Kit médico", 3),

    /** Reduz o custo do próximo movimento. */
    CORDA("Corda", 1);

    private final String nome;
    private final int valorPontuacao;

    TipoRecurso(String nome, int valorPontuacao) {
        this.nome = nome;
        this.valorPontuacao = valorPontuacao;
    }

    /**
     * Devolve o nome para mostrar ao utilizador.
     *
     * @return nome legível do tipo
     */
    public String getNome() {
        return nome;
    }

    /**
     * Pontos que um recurso deste tipo vale na pontuação final se não for utilizado.
     *
     * @return valor de pontuação
     */
    public int getValorPontuacao() {
        return valorPontuacao;
    }

    @Override
    public String toString() {
        return nome;
    }
}