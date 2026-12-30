package vulcao.modelo;

/**
 * Um sobrevivente a resgatar.
 *
 * <p><b>Urgência.</b> O enunciado define a urgência como o número de turnos que o
 * sobrevivente ainda pode esperar, a diminuir 1 no fim de cada turno. Em vez de a
 * decrementar em todos os sobreviventes, guarda-se o <i>turno-limite</i>
 * (urgência inicial mais os turnos acrescentados por kits médicos). A urgência restante
 * calcula-se a partir do número de turnos já concluídos. Como todos perdem 1 por turno,
 * a ordem entre sobreviventes por turno-limite nunca muda, o que permite usá-lo como
 * chave de uma fila de prioridade sem a reordenar a cada turno.</p>
 *
 * <p>A ordem natural é pelo turno-limite (o mais urgente primeiro) e, em caso de
 * empate, pelo identificador. Como o kit médico altera o turno-limite, um sobrevivente
 * que esteja numa fila de prioridade tem de ser removido e voltar a ser inserido
 * quando isso acontece.</p>
 */
public class Sobrevivente implements Comparable<Sobrevivente> {

    private final String id;
    private final String nome;
    private final int valor;
    private final int urgenciaInicial;
    private int urgenciaExtra;
    private boolean resgatado;

    /**
     * Cria um sobrevivente.
     *
     * @param id              identificador único
     * @param nome            nome para mostrar ao utilizador
     * @param valor           pontos que vale quando resgatado (maior que zero)
     * @param urgenciaInicial turnos que pode esperar no início da partida (maior que zero)
     * @throws IllegalArgumentException se algum argumento for inválido
     */
    public Sobrevivente(String id, String nome, int valor, int urgenciaInicial) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("O identificador do sobrevivente é obrigatório.");
        }
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do sobrevivente é obrigatório.");
        }
        if (valor <= 0) {
            throw new IllegalArgumentException("O valor do sobrevivente tem de ser maior que zero.");
        }
        if (urgenciaInicial <= 0) {
            throw new IllegalArgumentException("A urgência inicial tem de ser maior que zero.");
        }
        this.id = id;
        this.nome = nome;
        this.valor = valor;
        this.urgenciaInicial = urgenciaInicial;
        this.urgenciaExtra = 0;
        this.resgatado = false;
    }

    /**
     * Identificador único.
     *
     * @return identificador único
     */
    public String getId() {
        return id;
    }

    /**
     * Nome para mostrar ao utilizador.
     *
     * @return nome para mostrar ao utilizador
     */
    public String getNome() {
        return nome;
    }

    /**
     * Pontos que vale quando resgatado.
     *
     * @return pontos que vale quando resgatado
     */
    public int getValor() {
        return valor;
    }

    /**
     * Urgência inicial, tal como vem do mapa.
     *
     * @return urgência inicial, tal como vem do mapa
     */
    public int getUrgenciaInicial() {
        return urgenciaInicial;
    }

    /**
     * Turno-limite: número de turnos concluídos a partir do qual deixa de estar disponível.
     *
     * @return urgência inicial mais os turnos acrescentados
     */
    public int getTurnoLimite() {
        return urgenciaInicial + urgenciaExtra;
    }

    /**
     * Urgência restante depois de um certo número de turnos concluídos.
     *
     * @param turnosConcluidos turnos já terminados (0 no início da partida)
     * @return urgência restante, nunca negativa; 0 significa perdido
     */
    public int getUrgenciaRestante(int turnosConcluidos) {
        return Math.max(0, getTurnoLimite() - turnosConcluidos);
    }

    /**
     * Indica se ainda pode ser resgatado: não foi resgatado e a urgência restante é superior a zero.
     *
     * @param turnosConcluidos turnos já terminados
     * @return true se estiver disponível
     */
    public boolean estaDisponivel(int turnosConcluidos) {
        return !resgatado && getUrgenciaRestante(turnosConcluidos) > 0;
    }

    /**
     * Acrescenta turnos à urgência (efeito do kit médico).
     *
     * @param turnos turnos a acrescentar (maior que zero)
     * @throws IllegalArgumentException se turnos não for positivo
     */
    public void aumentarUrgencia(int turnos) {
        if (turnos <= 0) {
            throw new IllegalArgumentException("Os turnos a acrescentar têm de ser positivos.");
        }
        urgenciaExtra += turnos;
    }

    /**
     * True se já foi resgatado.
     *
     * @return true se já foi resgatado
     */
    public boolean isResgatado() {
        return resgatado;
    }

    /** Marca o sobrevivente como resgatado. */
    public void marcarResgatado() {
        resgatado = true;
    }

    @Override
    public int compareTo(Sobrevivente outro) {
        int c = Integer.compare(getTurnoLimite(), outro.getTurnoLimite());
        return (c != 0) ? c : id.compareTo(outro.id);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Sobrevivente)) return false;
        return id.equals(((Sobrevivente) o).id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        return nome + " (" + valor + " pts)";
    }
}