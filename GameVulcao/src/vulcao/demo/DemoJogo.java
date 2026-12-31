package vulcao.demo;

import vulcao.jogo.*;
import vulcao.modelo.*;

/**
 * Teste manual do motor do jogo: replica o exemplo ilustrativo do enunciado
 * (p. 3-4). Praia -> Vila (3), resgatar (2), Vila -> Caverna (5),
 * consultar (0, evento de perigo), Caverna -> Extração (4).
 */
public class DemoJogo {

    public static void main(String[] args) {
        // Locais
        Local praia = new Local("Praia", "Entrada");
        Local vila = new Local("Vila", "Aldeia");
        Local caverna = new Local("Caverna", "Gruta");
        Local extracao = new Local("Extracao", "Ponto de extração");

        // Sobrevivente na Vila (urgência 3, valor 10)
        Sobrevivente s = new Sobrevivente("S1", "Ana", 10, 3);
        vila.adicionarSobrevivente(s);

        // Recurso água na Vila
        vila.adicionarRecurso(new Recurso(TipoRecurso.AGUA));

        // Mapa: partida e extração no construtor; os restantes locais têm de ser
        // adicionados ANTES de se criar caminhos que os usem.
        MapaIlha mapa = new MapaIlha(praia, extracao);
        mapa.adicionarLocal(vila);
        mapa.adicionarLocal(caverna);
        mapa.adicionarCaminho(praia, vila, 3);
        mapa.adicionarCaminho(vila, caverna, 5);
        mapa.adicionarCaminho(caverna, extracao, 4);

        // Agenda: evento no turno 4 que bloqueia Vila-Caverna
        AgendaEventos agenda = new AgendaEventos();
        agenda.agendar(EventoPerigo.bloquear(4, "Vila", "Caverna"));

        // Motor com 15 de tempo
        MotorJogo motor = new MotorJogo(mapa, agenda, 15);

        System.out.println("=== Início ===");
        mostrarEstado(motor);

        // Turno 1: mover Praia -> Vila
        motor.mover(vila);
        motor.confirmarMovimento();
        motor.fimDoTurno();
        System.out.println("\n=== Turno 1: mover para Vila ===");
        mostrarEstado(motor);

        // Turno 2: resgatar
        motor.resgatar();
        motor.fimDoTurno();
        System.out.println("\n=== Turno 2: resgatar ===");
        mostrarEstado(motor);

        // Turno 3: mover Vila -> Caverna
        motor.mover(caverna);
        motor.confirmarMovimento();
        motor.fimDoTurno();
        System.out.println("\n=== Turno 3: mover para Caverna ===");
        mostrarEstado(motor);

        // Turno 4: consultar (evento de perigo é aplicado no fim)
        System.out.println("\n=== Turno 4: consultar ===");
        System.out.println(motor.consultar());
        motor.fimDoTurno();
        mostrarEstado(motor);

        // Turno 5: mover Caverna -> Extração
        motor.mover(extracao);
        motor.confirmarMovimento();
        motor.fimDoTurno();
        System.out.println("\n=== Turno 5: mover para Extração ===");
        mostrarEstado(motor);

        System.out.println("\n=== Fim ===");
        System.out.println("Terminado: " + motor.getEstado().isTerminado());
        System.out.println("Vitória: " + motor.getEstado().isVitoria());
        System.out.println("Pontuação final: " + motor.pontuacaoFinal());
        System.out.println("Registo:");
        for (Decisao d : motor.getRegisto()) {
            System.out.println("  " + d);
        }
    }

    private static void mostrarEstado(MotorJogo motor) {
        EstadoJogo e = motor.getEstado();
        System.out.println("Posição: " + e.getPosicao()
                + " | Tempo: " + e.getTempoRestante()
                + " | Turnos concluídos: " + e.getTurnosConcluidos()
                + " | Pontuação: " + e.getPontuacao()
                + " | Resgatados: " + e.getResgatados().size()
                + " | Recursos: " + e.getRecursos().size());
    }
}