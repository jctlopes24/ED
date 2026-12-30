package vulcao.modelo;

/**
 * Um recurso presente num local ou na posse do jogador.
 *
 * <p>Dois recursos são iguais se forem do mesmo tipo, pelo que remover um recurso
 * de uma lista remove o primeiro desse tipo.</p>
 */
public class Recurso {

    private final TipoRecurso tipo;

    /**
     * Cria um recurso.
     *
     * @param tipo tipo do recurso
     * @throws IllegalArgumentException se o tipo for nulo
     */
    public Recurso(TipoRecurso tipo) {
        if (tipo == null) {
            throw new IllegalArgumentException("O tipo de recurso é obrigatório.");
        }
        this.tipo = tipo;
    }

    /**
     * Devolve o tipo do recurso.
     *
     * @return tipo do recurso
     */
    public TipoRecurso getTipo() {
        return tipo;
    }

    /**
     * Pontos deste recurso na pontuação final, se não for utilizado.
     *
     * @return valor de pontuação
     */
    public int getValorPontuacao() {
        return tipo.getValorPontuacao();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Recurso)) return false;
        return tipo == ((Recurso) o).tipo;
    }

    @Override
    public int hashCode() {
        return tipo.hashCode();
    }

    @Override
    public String toString() {
        return tipo.getNome();
    }
}