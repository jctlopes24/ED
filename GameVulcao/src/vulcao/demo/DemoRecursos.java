package vulcao.demo;

import vulcao.jogo.*;
import vulcao.modelo.*;

/**
 * Teste dos recursos: pilha LIFO, água, corda e kit médico.
 */
public class DemoRecursos {

    public static void main(String[] args) {
        Local praia = new Local("Praia", "Entrada");
        Local vila = new Local("Vila", "Aldeia");
        Local extracao = new Local("Extracao", "Ponto de extração");

        // Água e Corda na Praia; Kit médico na Vila
        praia.adicionarRecurso(new Recurso(TipoRecurso.AGUA));
        praia.adicionarRecurso(new Recurso(TipoRecurso.CORDA));
        vila.adicionarRecurso(new Recurso(TipoRecurso.KIT_MEDICO));
        Sobrevivente s = new Sobrevivente("S1", "Ana", 10, 1);
        vila.adicionarSobrevivente(s);

        MapaIlha mapa = new MapaIlha(praia, extracao);
        mapa.adicionarLocal(vila);
        mapa.adicionarCaminho(praia, vila, 4);
        mapa.adicionarCaminho(vila, extracao, 4);

        MotorJogo motor = new MotorJogo(mapa, new AgendaEventos(), 10);
        EstadoJogo e = motor.getEstado();

        System.out.println("=== Recursos ===");
        System.out.println("Tempo inicial: " + e.getTempoRestante());

        // 1) Apanhar Água e depois Corda -> a Corda fica no topo (LIFO)
        motor.apanharRecurso(TipoRecurso.AGUA);
        motor.apanharRecurso(TipoRecurso.CORDA);
        System.out.println("Pilha (topo->base): " + e.getRecursos());

        // 2) Usar o topo -> deve ser a Corda
        motor.usarRecurso();
        System.out.println("Depois de usar topo, pilha: " + e.getRecursos());
        System.out.println("Corda ativa: " + motor.isCordaAtiva());

        // 3) Mover com corda ativa: custo 4 -> 2 (-50%)
        motor.mover(vila);
        motor.confirmarMovimento();
        System.out.println("Depois de mover com corda, tempo: " + e.getTempoRestante()
                + " (esperado 10 - 2 = 8)");
        System.out.println("Corda ativa depois do movimento: " + motor.isCordaAtiva());

        // 4) Usar a Água -> +5 tempo
        motor.usarRecurso();
        System.out.println("Depois de usar Água, tempo: " + e.getTempoRestante()
                + " (esperado 8 + 5 = 13)");

        // 5) Kit médico na Vila: Ana tem urgência 1, kit dá +3 -> 4
        System.out.println("Urgência inicial de Ana: " + s.getUrgenciaRestante(e.getTurnosConcluidos()));
        motor.apanharRecurso(TipoRecurso.KIT_MEDICO);
        motor.usarRecurso();
        System.out.println("Urgência depois do kit: " + s.getUrgenciaRestante(e.getTurnosConcluidos())
                + " (esperado 4)");
        System.out.println("Pilha final: " + e.getRecursos());
    }
}