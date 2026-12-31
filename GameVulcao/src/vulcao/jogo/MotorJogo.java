package vulcao.jogo;

import vulcao.estruturas.DoubleLinkedUnorderedList;
import vulcao.estruturas.LinkedStack;
import vulcao.estruturas.UnorderedListADT;
import vulcao.modelo.*;

import java.util.Iterator;

/**
 * Motor do jogo: ciclo do turno, ações do jogador, fim de jogo e pontuação
 * (enunciado, p. 1-4).
 *
 * <p>Sequência de um turno (enunciado, p. 3):
 * <ol>
 *   <li>o jogador escolhe uma ação;</li>
 *   <li>se houver tempo suficiente, a ação é executada; num movimento, o jogador
 *       pode desfazê-lo antes de confirmar;</li>
 *   <li>o tempo restante é atualizado;</li>
 *   <li>a urgência de todos os sobreviventes disponíveis diminui 1
 *       (incrementa-se o contador de turnos concluídos);</li>
 *   <li>aplica-se o evento de perigo agendado para este turno, se houver;</li>
 *   <li>verifica-se o fim de jogo.</li>
 * </ol>
 * </p>
 *
 * <p>Valores numéricos definidos pelo grupo (a documentar no relatório):
 * resgate = 2; água devolve +5 tempo; corda reduz 50% no próximo movimento;
 * kit médico acrescenta 3 turnos de urgência; penalização por evento sofrido = 5
 * pontos.</p>
 */
public class MotorJogo {

    /** Custo fixo de uma ação de resgate. */
    public static final int CUSTO_RESGATE = 2;
    /** Tempo devolvido pela água. */
    public static final int EFEITO_AGUA = 5;
    /** Percentagem de redução do custo do próximo movimento pela corda. */
    public static final int REDUCAO_CORDA_PERCENT = 50;
    /** Turnos de urgência acrescentados pelo kit médico. */
    public static final int EFEITO_KIT_MEDICO = 3;
    /** Penalização por cada evento sofrido. */
    public static final int PENALIZACAO_EVENTO = 5;

    private final MapaIlha mapa;
    private final AgendaEventos agenda;
    private final EstadoJogo estado;
    private final RegistoDecisoes registo;
    private final IndiceSobreviventes indiceSobreviventes;
    private final IndiceVisitados indiceVisitados;
    private final CalculadoraRotas rotas;

    /** Pilha para desfazer o último movimento antes de o confirmar (Aula 4, slide 10). */
    private final LinkedStack<MovimentoPendente> movimentoPendente;

    /** Próximo movimento beneficiado pela corda (se houver). */
    private boolean cordaAtiva;

    /** Eventos sofridos na partida (para o relatório final). */
    private final UnorderedListADT<EventoPerigo> eventosSofridos;

    /** Locais já registados no índice de visitados (evita duplicados na PQ). */
    private final UnorderedListADT<Local> visitados;

    /**
     * Cria o motor do jogo.
     *
     * @param mapa         mapa da ilha
     * @param agenda       agenda de eventos
     * @param tempoInicial tempo restante no início
     */
    public MotorJogo(MapaIlha mapa, AgendaEventos agenda, int tempoInicial) {
        this.mapa = mapa;
        this.agenda = agenda;
        this.estado = new EstadoJogo(mapa.getPartida(), tempoInicial);
        this.registo = new RegistoDecisoes();
        this.indiceSobreviventes = new IndiceSobreviventes(mapa);
        this.indiceSobreviventes.reconstruir(0);
        this.indiceVisitados = new IndiceVisitados(mapa);
        this.indiceVisitados.registarVisita(mapa.getPartida());
        this.rotas = new CalculadoraRotas(mapa);
        this.movimentoPendente = new LinkedStack<>();
        this.cordaAtiva = false;
        this.eventosSofridos = new DoubleLinkedUnorderedList<>();
        this.visitados = new DoubleLinkedUnorderedList<>();
        this.visitados.addToRear(mapa.getPartida());
        marcarConhecidosAdjacentes(mapa.getPartida());
    }

    public EstadoJogo getEstado() { return estado; }
    public RegistoDecisoes getRegisto() { return registo; }
    public MapaIlha getMapa() { return mapa; }
    public CalculadoraRotas getRotas() { return rotas; }
    public IndiceSobreviventes getIndiceSobreviventes() { return indiceSobreviventes; }
    public IndiceVisitados getIndiceVisitados() { return indiceVisitados; }
    public UnorderedListADT<EventoPerigo> getEventosSofridos() { return eventosSofridos; }
    public boolean isCordaAtiva() { return cordaAtiva; }

    // ---------------------------------------------------------------
    // Ações do jogador (enunciado, p. 1-2 e 4)
    // ---------------------------------------------------------------

    /**
     * Executa a ação de movimento para um local adjacente.
     *
     * @param destino local de destino (tem de ser adjacente)
     * @return true se o movimento foi executado
     */
    public boolean mover(Local destino) {
        if (estado.isTerminado()) return false;
        Local origem = estado.getPosicao();
        Caminho caminho = mapa.procurarCaminho(origem, destino);
        if (caminho == null || caminho.isBloqueado()) {
            registarRecusada(AcaoJogador.MOVER,
                    "Caminho inexistente ou bloqueado: " + origem + " -> " + destino);
            return false;
        }
        int custo = caminho.getCustoAtual();
        boolean usouCorda = false;
        if (cordaAtiva) {
            custo = Math.max(1, custo * (100 - REDUCAO_CORDA_PERCENT) / 100);
            usouCorda = true;
        }
        if (estado.getTempoRestante() < custo) {
            registarRecusada(AcaoJogador.MOVER,
                    "Tempo insuficiente para mover " + origem + " -> " + destino
                            + " (custo " + custo + ", tempo " + estado.getTempoRestante() + ")");
            return false;
        }
        estado.setTempoRestante(estado.getTempoRestante() - custo);
        estado.setPosicao(destino);
        estado.marcarConhecido(destino);
        marcarConhecidosAdjacentes(destino);
        if (!visitados.contains(destino)) {
            visitados.addToRear(destino);
            indiceVisitados.registarVisita(destino);
        }
        if (usouCorda) {
            cordaAtiva = false;
        }
        movimentoPendente.push(new MovimentoPendente(origem, destino, caminho, custo, usouCorda));
        registarExecutada(AcaoJogador.MOVER,
                "Mover: " + origem + " -> " + destino + " (custo " + custo + ")");
        return true;
    }

    /**
     * Desfaz o último movimento antes de o confirmar, sem custo (enunciado, p. 3).
     *
     * @return true se havia movimento pendente e foi desfeito
     */
    public boolean desfazerMovimento() {
        if (movimentoPendente.isEmpty()) {
            return false;
        }
        MovimentoPendente mp = movimentoPendente.pop();
        estado.setPosicao(mp.getOrigem());
        estado.setTempoRestante(estado.getTempoRestante() + mp.getCustoPago());
        if (mp.isUsouCorda()) {
            cordaAtiva = true;
        }
        registarExecutada(AcaoJogador.DESFAZER_MOVIMENTO,
                "Desfazer: " + mp.getDestino() + " -> " + mp.getOrigem());
        return true;
    }

    /**
     * Confirma o movimento pendente (limpa a pilha). Deve ser chamado pelo menu
     * depois de o jogador decidir não desfazer.
     */
    public void confirmarMovimento() {
        while (!movimentoPendente.isEmpty()) {
            movimentoPendente.pop();
        }
    }

    /**
     * Resgata um sobrevivente disponível no local atual.
     *
     * @return true se o resgate foi executado
     */
    public boolean resgatar() {
        if (estado.isTerminado()) return false;
        Local local = estado.getPosicao();
        Sobrevivente alvo = null;
        Iterator<Sobrevivente> it = local.getSobreviventes().iterator();
        while (it.hasNext()) {
            Sobrevivente s = it.next();
            if (s.estaDisponivel(estado.getTurnosConcluidos())) {
                alvo = s;
                break;
            }
        }
        if (alvo == null) {
            registarRecusada(AcaoJogador.RESGATAR, "Não há sobrevivente disponível em " + local);
            return false;
        }
        if (estado.getTempoRestante() < CUSTO_RESGATE) {
            registarRecusada(AcaoJogador.RESGATAR,
                    "Tempo insuficiente para resgatar " + alvo.getNome()
                            + " (custo " + CUSTO_RESGATE + ")");
            return false;
        }
        estado.setTempoRestante(estado.getTempoRestante() - CUSTO_RESGATE);
        alvo.marcarResgatado();
        estado.adicionarPontuacao(alvo.getValor());
        estado.getResgatados().addToRear(alvo);
        indiceSobreviventes.reconstruir(estado.getTurnosConcluidos());
        registarExecutada(AcaoJogador.RESGATAR,
                "Resgatar " + alvo.getNome() + " (+" + alvo.getValor() + " pts)");
        return true;
    }

    /**
     * Apanha um recurso presente no local atual (sem custo de tempo).
     *
     * @param tipo tipo de recurso a apanhar
     * @return true se foi apanhado
     */
    public boolean apanharRecurso(TipoRecurso tipo) {
        if (estado.isTerminado()) return false;
        Local local = estado.getPosicao();
        Recurso alvo = null;
        Iterator<Recurso> it = local.getRecursos().iterator();
        while (it.hasNext()) {
            Recurso r = it.next();
            if (r.getTipo() == tipo) {
                alvo = r;
                break;
            }
        }
        if (alvo == null) {
            registarRecusada(AcaoJogador.APANHAR_RECURSO, "Não há " + tipo + " em " + local);
            return false;
        }
        local.getRecursos().remove(alvo);
        estado.getRecursos().push(alvo);
        registarExecutada(AcaoJogador.APANHAR_RECURSO, "Apanhar " + tipo + " em " + local);
        return true;
    }

    /**
     * Usa o recurso no topo da pilha (LIFO: último apanhado é o primeiro a usar).
     *
     * @return true se o recurso foi usado
     */
    public boolean usarRecurso() {
        if (estado.isTerminado()) return false;
        if (estado.getRecursos().isEmpty()) {
            registarRecusada(AcaoJogador.USAR_RECURSO, "Não há recursos na pilha");
            return false;
        }
        Recurso r = estado.getRecursos().peek();
        switch (r.getTipo()) {
            case AGUA:
                estado.getRecursos().pop();
                estado.setTempoRestante(estado.getTempoRestante() + EFEITO_AGUA);
                registarExecutada(AcaoJogador.USAR_RECURSO,
                        "Usar Água (+" + EFEITO_AGUA + " tempo)");
                return true;
            case CORDA:
                estado.getRecursos().pop();
                cordaAtiva = true;
                registarExecutada(AcaoJogador.USAR_RECURSO,
                        "Usar Corda (-" + REDUCAO_CORDA_PERCENT + "% no próximo movimento)");
                return true;
            case KIT_MEDICO:
                Sobrevivente alvo = null;
                Iterator<Sobrevivente> it = estado.getPosicao().getSobreviventes().iterator();
                while (it.hasNext()) {
                    Sobrevivente s = it.next();
                    if (s.estaDisponivel(estado.getTurnosConcluidos())) {
                        alvo = s;
                        break;
                    }
                }
                if (alvo == null) {
                    registarRecusada(AcaoJogador.USAR_RECURSO,
                            "Kit médico sem sobrevivente disponível no local atual");
                    return false;
                }
                estado.getRecursos().pop();
                alvo.aumentarUrgencia(EFEITO_KIT_MEDICO);
                indiceSobreviventes.reconstruir(estado.getTurnosConcluidos());
                registarExecutada(AcaoJogador.USAR_RECURSO,
                        "Usar Kit médico em " + alvo.getNome()
                                + " (+" + EFEITO_KIT_MEDICO + " turnos)");
                return true;
            default:
                return false;
        }
    }

    /**
     * Consulta os locais conhecidos (sem custo de tempo).
     *
     * @return descrição textual dos locais conhecidos
     */
    public String consultar() {
        StringBuilder sb = new StringBuilder("Locais conhecidos:\n");
        Iterator<Local> itLocais = estado.getConhecidos().iterator();
        while (itLocais.hasNext()) {
            Local l = itLocais.next();
            sb.append(" - ").append(l.getId()).append(": ").append(l.getDescricao()).append('\n');
            Iterator<Caminho> itC = mapa.getCaminhos().iterator();
            while (itC.hasNext()) {
                Caminho c = itC.next();
                if (!c.isBloqueado() && (c.getOrigem().equals(l) || c.getDestino().equals(l))) {
                    sb.append("     -> ").append(c.getOutroExtremo(l))
                            .append(" (custo ").append(c.getCustoAtual()).append(")\n");
                }
            }
        }
        registarExecutada(AcaoJogador.CONSULTAR, "Consultar locais conhecidos");
        return sb.toString();
    }

    // ---------------------------------------------------------------
    // Fim do turno (enunciado, p. 3)
    // ---------------------------------------------------------------

    /**
     * Avança para o fim do turno: urgência, evento agendado e verificação de fim de jogo.
     * Deve ser chamado depois de cada ação (ou tentativa de ação) que conta como turno.
     */
    public void fimDoTurno() {
        if (estado.isTerminado()) return;

        // Passo 3: tempo já atualizado na ação.
        // Passo 4: urgência diminui 1 em todos os disponíveis.
        estado.setTurnosConcluidos(estado.getTurnosConcluidos() + 1);
        indiceSobreviventes.removerPerdidos(estado.getTurnosConcluidos());

        // Passo 5: evento de perigo agendado para este turno.
        int antes = eventosSofridos.size();
        agenda.aplicarDoTurno(estado.getTurnosConcluidos(), mapa,
                estado.getPosicao(), eventosSofridos);
        int novos = eventosSofridos.size() - antes;
        if (novos > 0) {
            estado.setPenalizacoes(estado.getPenalizacoes() + novos * PENALIZACAO_EVENTO);
        }

        // Passo 6: fim de jogo.
        verificarFimDeJogo();
    }

    /**
     * Verifica a condição de fim de jogo (enunciado, p. 4).
     */
    private void verificarFimDeJogo() {
        if (estado.getPosicao().equals(mapa.getExtracao())) {
            estado.setTerminado(true);
            estado.setVitoria(true);
            return;
        }
        if (estado.getTempoRestante() <= 0) {
            estado.setTerminado(true);
            estado.setVitoria(false);
        }
    }

    /**
     * Pontuação final: resgatados + recursos não usados - penalizações (enunciado, p. 4).
     *
     * @return pontuação final
     */
    public int pontuacaoFinal() {
        int total = 0;
        Iterator<Sobrevivente> itS = estado.getResgatados().iterator();
        while (itS.hasNext()) {
            total += itS.next().getValor();
        }
        Iterator<Recurso> itR = estado.getRecursos().iterator();
        while (itR.hasNext()) {
            total += itR.next().getValorPontuacao();
        }
        total -= estado.getPenalizacoes();
        return total;
    }

    // ---------------------------------------------------------------
    // Auxiliares
    // ---------------------------------------------------------------

    private void marcarConhecidosAdjacentes(Local local) {
        Iterator<Local> it = mapa.adjacentes(local);
        while (it.hasNext()) {
            estado.marcarConhecido(it.next());
        }
    }

    private void registarExecutada(AcaoJogador acao, String desc) {
        registo.registar(new Decisao(estado.getTurnosConcluidos() + 1, acao, desc,
                estado.getTempoRestante(), true));
    }

    private void registarRecusada(AcaoJogador acao, String desc) {
        registo.registar(new Decisao(estado.getTurnosConcluidos() + 1, acao, desc,
                estado.getTempoRestante(), false));
    }
}