package vulcao.jogo;

import vulcao.modelo.*;

import java.util.Iterator;

/**
 * Agente simples de simulação (enunciado, p. 5).
 *
 * <p>Estratégia: se há sobrevivente disponível no local atual, resgata o mais urgente;
 * se há recurso no local atual, apanha-o; se o tempo está baixo e há água na pilha,
 * usa-a; caso contrário, move-se pelo caminho de menor custo em direção à extração.
 * Termina quando o jogo termina.</p>
 */
public class Simulador {

    private final MotorJogo motor;

    public Simulador(MotorJogo motor) {
        this.motor = motor;
    }

    /**
     * Executa a partida em modo de simulação até ao fim.
     */
    public void executar() {
        while (!motor.getEstado().isTerminado()) {
            boolean agiu = false;

            // 1) resgatar sobrevivente disponível no local
            Local local = motor.getEstado().getPosicao();
            for (Sobrevivente s : local.getSobreviventes()) {
                if (s.estaDisponivel(motor.getEstado().getTurnosConcluidos())) {
                    agiu = motor.resgatar();
                    break;
                }
            }

            // 2) apanhar recurso no local
            if (!agiu) {
                for (Recurso r : local.getRecursos()) {
                    agiu = motor.apanharRecurso(r.getTipo());
                    break;
                }
            }

            // 3) usar água se o tempo estiver baixo
            if (!agiu && motor.getEstado().getTempoRestante() <= 5
                    && !motor.getEstado().getRecursos().isEmpty()
                    && motor.getEstado().getRecursos().peek().getTipo() == TipoRecurso.AGUA) {
                agiu = motor.usarRecurso();
            }

            // 4) mover pelo caminho de menor custo para a extração
            if (!agiu) {
                Local proximo = motor.getRotas().proximoPasso(local, motor.getMapa().getExtracao());
                if (proximo != null) {
                    agiu = motor.mover(proximo);
                }
            }

            // 5) se não conseguiu agir, tenta consultar (conta como turno) ou termina
            if (!agiu) {
                motor.consultar();
            }

            motor.confirmarMovimento();
            motor.fimDoTurno();
        }
    }
}