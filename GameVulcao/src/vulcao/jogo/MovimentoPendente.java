package vulcao.jogo;

import vulcao.modelo.Caminho;
import vulcao.modelo.Local;

/**
 * Movimento executado no turno atual, ainda não confirmado (enunciado, p. 3, passo 2).
 * Permite desfazer o último movimento antes de o confirmar, sem custo.
 */
public class MovimentoPendente {

    private final Local origem;
    private final Local destino;
    private final Caminho caminho;
    private final int custoPago;
    private final boolean usouCorda;

    public MovimentoPendente(Local origem, Local destino, Caminho caminho,
                             int custoPago, boolean usouCorda) {
        this.origem = origem;
        this.destino = destino;
        this.caminho = caminho;
        this.custoPago = custoPago;
        this.usouCorda = usouCorda;
    }

    public Local getOrigem() { return origem; }
    public Local getDestino() { return destino; }
    public Caminho getCaminho() { return caminho; }
    public int getCustoPago() { return custoPago; }
    public boolean isUsouCorda() { return usouCorda; }
}