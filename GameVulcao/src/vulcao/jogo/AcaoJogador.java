package vulcao.jogo;

/**
 * Ações que o jogador pode escolher num turno (enunciado, p. 1-2 e 4).
 */
public enum AcaoJogador {
    /** Mover para um local adjacente (custo = custo atual do caminho). */
    MOVER,
    /** Resgatar um sobrevivente no local atual (custo fixo). */
    RESGATAR,
    /** Apanhar um recurso no local atual (sem custo). */
    APANHAR_RECURSO,
    /** Usar um recurso da pilha (sem custo de tempo; efeito imediato). */
    USAR_RECURSO,
    /** Consultar os locais conhecidos (sem custo). */
    CONSULTAR,
    /** Desfazer o último movimento antes de o confirmar (sem custo). */
    DESFAZER_MOVIMENTO,
    /** Terminar a partida (usado pelo modo de simulação / menu). */
    SAIR
}