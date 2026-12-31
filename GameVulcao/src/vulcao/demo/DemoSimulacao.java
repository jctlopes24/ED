package vulcao.demo;

import vulcao.jogo.*;
import vulcao.modelo.*;

/**
 * Teste do modo de simulação (agente automático) no exemplo do enunciado.
 */
public class DemoSimulacao {

    public static void main(String[] args) {
        Local praia = new Local("Praia", "Entrada");
        Local vila = new Local("Vila", "Aldeia");
        Local caverna = new Local("Caverna", "Gruta");
        Local extracao = new Local("Extracao", "Ponto de extração");

        vila.adicionarSobrevivente(new Sobrevivente("S1", "Ana", 10, 3));
        vila.adicionarRecurso(new Recurso(TipoRecurso.AGUA));

        MapaIlha mapa = new MapaIlha(praia, extracao);
        mapa.adicionarLocal(vila);
        mapa.adicionarLocal(caverna);
        mapa.adicionarCaminho(praia, vila, 3);
        mapa.adicionarCaminho(vila, caverna, 5);
        mapa.adicionarCaminho(caverna, extracao, 4);

        AgendaEventos agenda = new AgendaEventos();
        agenda.agendar(EventoPerigo.bloquear(4, "Vila", "Caverna"));

        MotorJogo motor = new MotorJogo(mapa, agenda, 15);
        Simulador sim = new Simulador(motor);
        sim.executar();

        EstadoJogo e = motor.getEstado();
        System.out.println("=== Simulação ===");
        System.out.println("Terminado: " + e.isTerminado());
        System.out.println("Vitória: " + e.isVitoria());
        System.out.println("Posição: " + e.getPosicao());
        System.out.println("Tempo: " + e.getTempoRestante());
        System.out.println("Turnos concluídos: " + e.getTurnosConcluidos());
        System.out.println("Resgatados: " + e.getResgatados().size());
        System.out.println("Pontuação final: " + motor.pontuacaoFinal());
        System.out.println("Registo:");
        for (Decisao d : motor.getRegisto()) {
            System.out.println("  " + d);
        }
    }
}