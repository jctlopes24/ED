package vulcao.jogo;

import vulcao.estruturas.DoubleLinkedUnorderedList;
import vulcao.estruturas.LinkedStack;
import vulcao.estruturas.UnorderedListADT;
import vulcao.modelo.Local;
import vulcao.modelo.Recurso;
import vulcao.modelo.Sobrevivente;

/**
 * Estado corrente da partida (enunciado, p. 1-5).
 *
 * <p>Os locais conhecidos e os sobreviventes resgatados usam listas não ordenadas
 * do grupo; os recursos do jogador usam uma pilha (LIFO) do grupo; o registo
 * cronológico usa uma fila (FIFO) do grupo.</p>
 */
public class EstadoJogo {

    private Local posicao;
    private int tempoRestante;
    private int pontuacao;
    private final UnorderedListADT<Local> conhecidos;
    private final UnorderedListADT<Sobrevivente> resgatados;
    private final LinkedStack<Recurso> recursos;
    private int turnosConcluidos;
    private int penalizacoes;
    private boolean terminado;
    private boolean vitoria;

    public EstadoJogo(Local partida, int tempoInicial) {
        this.posicao = partida;
        this.tempoRestante = tempoInicial;
        this.pontuacao = 0;
        this.conhecidos = new DoubleLinkedUnorderedList<>();
        this.resgatados = new DoubleLinkedUnorderedList<>();
        this.recursos = new LinkedStack<>();
        this.turnosConcluidos = 0;
        this.penalizacoes = 0;
        this.terminado = false;
        this.vitoria = false;
        conhecidos.addToRear(partida);
    }

    public Local getPosicao() { return posicao; }
    public void setPosicao(Local posicao) { this.posicao = posicao; }
    public int getTempoRestante() { return tempoRestante; }
    public void setTempoRestante(int t) { this.tempoRestante = t; }
    public int getPontuacao() { return pontuacao; }
    public void setPontuacao(int p) { this.pontuacao = p; }
    public void adicionarPontuacao(int p) { this.pontuacao += p; }
    public UnorderedListADT<Local> getConhecidos() { return conhecidos; }
    public UnorderedListADT<Sobrevivente> getResgatados() { return resgatados; }
    public LinkedStack<Recurso> getRecursos() { return recursos; }
    public int getTurnosConcluidos() { return turnosConcluidos; }
    public void setTurnosConcluidos(int t) { this.turnosConcluidos = t; }
    public int getPenalizacoes() { return penalizacoes; }
    public void setPenalizacoes(int p) { this.penalizacoes = p; }
    public boolean isTerminado() { return terminado; }
    public void setTerminado(boolean t) { this.terminado = t; }
    public boolean isVitoria() { return vitoria; }
    public void setVitoria(boolean v) { this.vitoria = v; }

    /**
     * Marca um local como conhecido (visitado ou adjacente a visitado).
     *
     * @param local local a marcar
     */
    public void marcarConhecido(Local local) {
        if (!conhecidos.contains(local)) {
            conhecidos.addToRear(local);
        }
    }

    /**
     * Indica se um local é conhecido.
     *
     * @param local local a verificar
     * @return true se conhecido
     */
    public boolean isConhecido(Local local) {
        return conhecidos.contains(local);
    }
}