package vulcao.demo;

import vulcao.jogo.*;
import vulcao.modelo.*;

/**
 * Teste dos índices: sobrevivente mais urgente e local visitado mais próximo
 * da extração (enunciado, p. 5).
 */
public class DemoIndices {

    public static void main(String[] args) {
        Local praia = new Local("Praia", "Entrada");
        Local vila = new Local("Vila", "Aldeia");
        Local caverna = new Local("Caverna", "Gruta");
        Local extracao = new Local("Extracao", "Ponto de extração");

        // Dois sobreviventes: um mais urgente na Vila, outro menos urgente na Caverna
        vila.adicionarSobrevivente(new Sobrevivente("S1", "Ana", 10, 2));
        caverna.adicionarSobrevivente(new Sobrevivente("S2", "Rui", 20, 5));

        MapaIlha mapa = new MapaIlha(praia, extracao);
        mapa.adicionarLocal(vila);
        mapa.adicionarLocal(caverna);
        mapa.adicionarCaminho(praia, vila, 3);
        mapa.adicionarCaminho(vila, caverna, 5);
        mapa.adicionarCaminho(caverna, extracao, 4);
        // atalho Praia -> Caverna com custo 10 (mais caro que via Vila? não: 3+5=8)
        // O caminho mínimo Praia->Extracao é Praia->Vila->Caverna->Extracao = 12.

        MotorJogo motor = new MotorJogo(mapa, new AgendaEventos(), 20);
        EstadoJogo e = motor.getEstado();

        System.out.println("=== Índices ===");

        // Mais urgente: Ana (turno-limite 2) vs Rui (5) -> Ana
        Sobrevivente maisUrgente = motor.getIndiceSobreviventes().maisUrgente();
        System.out.println("Mais urgente: " + maisUrgente.getNome()
                + " (turno-limite " + maisUrgente.getTurnoLimite() + ")");

        // Visitar Praia (já registada), Vila e Caverna
        motor.mover(vila);
        motor.confirmarMovimento();
        System.out.println("Visitados -> mais próximo da extração: "
                + motor.getIndiceVisitados().maisProximoDaExtracao()
                + " (custo " + motor.getIndiceVisitados().custoMaisProximo() + ")");

        motor.mover(caverna);
        motor.confirmarMovimento();
        System.out.println("Depois de visitar Caverna -> mais próximo: "
                + motor.getIndiceVisitados().maisProximoDaExtracao()
                + " (custo " + motor.getIndiceVisitados().custoMaisProximo() + ")");

        // O mais próximo deve ser a Caverna (custo 4 até à extração), não a Vila (custo 9)
        System.out.println("Custo Praia->Extracao: " + mapa.custoMelhorCaminho(praia, extracao));
        System.out.println("Custo Vila->Extracao: " + mapa.custoMelhorCaminho(vila, extracao));
        System.out.println("Custo Caverna->Extracao: " + mapa.custoMelhorCaminho(caverna, extracao));
    }
}