package vulcao.demo;

import vulcao.jogo.*;
import vulcao.modelo.*;

/**
 * Teste de desfazer o último movimento antes de o confirmar (enunciado, p. 3).
 */
public class DemoDesfazer {

    public static void main(String[] args) {
        Local praia = new Local("Praia", "Entrada");
        Local vila = new Local("Vila", "Aldeia");
        Local extracao = new Local("Extracao", "Ponto de extração");

        MapaIlha mapa = new MapaIlha(praia, extracao);
        mapa.adicionarLocal(vila);
        mapa.adicionarCaminho(praia, vila, 3);
        mapa.adicionarCaminho(vila, extracao, 4);

        MotorJogo motor = new MotorJogo(mapa, new AgendaEventos(), 10);
        EstadoJogo e = motor.getEstado();

        System.out.println("=== Desfazer movimento ===");
        System.out.println("Posição inicial: " + e.getPosicao() + " | tempo " + e.getTempoRestante());

        motor.mover(vila);
        System.out.println("Depois de mover: " + e.getPosicao() + " | tempo " + e.getTempoRestante());

        motor.desfazerMovimento();
        System.out.println("Depois de desfazer: " + e.getPosicao() + " | tempo " + e.getTempoRestante()
                + " (esperado Praia | 10)");

        // Mover outra vez e confirmar
        motor.mover(vila);
        motor.confirmarMovimento();
        System.out.println("Depois de mover e confirmar: " + e.getPosicao()
                + " | tempo " + e.getTempoRestante());

        // Tentar desfazer depois de confirmar -> não deve fazer nada
        boolean desfez = motor.desfazerMovimento();
        System.out.println("Desfazer depois de confirmar: " + desfez
                + " | posição " + e.getPosicao());
    }
}