package vulcao.modelo;

/**
 * Um caminho bidirecional entre dois locais, com custo em tempo. É uma aresta do grafo do mapa.
 *
 * O custo atual pode aumentar por eventos de perigo; o custo original guarda-se à parte.
 * Quando um aumento percentual não dá um valor inteiro, o custo é arredondado para cima
 *Um caminho bloqueado nunca volta a abrir.
 */
public class Caminho {

    private final Local origem;
    private final Local destino;
    private final int custoOriginal;
    private int custoAtual;
    private boolean bloqueado;

    /**
     * Cria um caminho.
     *
     * @param origem  um dos extremos
     * @param destino o outro extremo (diferente de origem)
     * @param custo   custo em tempo (maior que zero)
     * @throws IllegalArgumentException se os locais forem nulos ou iguais, ou se o custo não for positivo
     */
    public Caminho(Local origem, Local destino, int custo) {
        if (origem == null || destino == null) {
            throw new IllegalArgumentException("Os dois extremos do caminho são obrigatórios.");
        }
        if (origem.equals(destino)) {
            throw new IllegalArgumentException("Um caminho tem de ligar dois locais diferentes.");
        }
        if (custo <= 0) {
            throw new IllegalArgumentException("O custo do caminho tem de ser maior que zero.");
        }
        this.origem = origem;
        this.destino = destino;
        this.custoOriginal = custo;
        this.custoAtual = custo;
        this.bloqueado = false;
    }

    /**
     * Um dos extremos.
     *
     * @return um dos extremos
     */
    public Local getOrigem() {
        return origem;
    }

    /**
     * O outro extremo.
     *
     * @return o outro extremo
     */
    public Local getDestino() {
        return destino;
    }

    /**
     * Custo que o caminho tinha no mapa original.
     *
     * @return custo que o caminho tinha no mapa original
     */
    public int getCustoOriginal() {
        return custoOriginal;
    }

    /**
     * Custo atual, o que um movimento paga neste momento.
     *
     * @return custo atual, o que um movimento paga neste momento
     */
    public int getCustoAtual() {
        return custoAtual;
    }

    /**
     * True se o caminho está bloqueado e não pode ser percorrido.
     *
     * @return true se o caminho está bloqueado e não pode ser percorrido
     */
    public boolean isBloqueado() {
        return bloqueado;
    }

    /**
     * Indica se este caminho liga os dois locais, em qualquer sentido.
     *
     * @param a um local
     * @param b outro local
     * @return true se ligar a e b
     */
    public boolean liga(Local a, Local b) {
        return (origem.equals(a) && destino.equals(b)) || (origem.equals(b) && destino.equals(a));
    }

    /**
     * Devolve o extremo oposto a um dado local.
     *
     * @param local um dos extremos do caminho
     * @return o outro extremo
     * @throws IllegalArgumentException se o local não for extremo deste caminho
     */
    public Local getOutroExtremo(Local local) {
        if (origem.equals(local)) {
            return destino;
        }
        if (destino.equals(local)) {
            return origem;
        }
        throw new IllegalArgumentException(local + " não é extremo deste caminho.");
    }

    /** Bloqueia o caminho permanentemente. */
    public void bloquear() {
        bloqueado = true;
    }

    /**
     * Aumenta o custo atual numa percentagem, arredondando para cima.
     *
     * @param percentagem aumento em percentagem (maior que zero)
     * @throws IllegalArgumentException se a percentagem não for positiva
     */
    public void aumentarCusto(int percentagem) {
        if (percentagem <= 0) {
            throw new IllegalArgumentException("A percentagem de aumento tem de ser positiva.");
        }
        custoAtual = (custoAtual * (100 + percentagem) + 99) / 100;
    }

    @Override
    public String toString() {
        return origem + " <-> " + destino + " (" + custoAtual + (bloqueado ? ", bloqueado" : "") + ")";
    }
}