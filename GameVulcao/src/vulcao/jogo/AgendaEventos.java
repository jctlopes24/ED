package vulcao.jogo;

import vulcao.estruturas.DoubleLinkedOrderedList;
import vulcao.estruturas.DoubleLinkedUnorderedList;
import vulcao.estruturas.UnorderedListADT;
import vulcao.modelo.EventoPerigo;
import vulcao.modelo.Local;

import java.util.Iterator;

/**
 * Agenda dos eventos de perigo, por ordem de turno (enunciado, p. 2-3; Aula 6).
 *
 * <p>Usa uma {@link DoubleLinkedOrderedList} porque {@link EventoPerigo} implementa
 * {@link Comparable} por turno e a inserção é estável: eventos do mesmo turno ficam
 * pela ordem em que foram carregados do JSON.</p>
 */
public class AgendaEventos implements Iterable<EventoPerigo> {

    private final DoubleLinkedOrderedList<EventoPerigo> eventos;

    public AgendaEventos() {
        this.eventos = new DoubleLinkedOrderedList<>();
    }

    /**
     * Agenda um evento.
     *
     * @param evento evento a agendar
     */
    public void agendar(EventoPerigo evento) {
        if (evento == null) {
            throw new IllegalArgumentException("O evento é obrigatório.");
        }
        eventos.add(evento);
    }

    /**
     * Próximo evento a ocorrer, ou null se não houver.
     *
     * @return próximo evento
     */
    public EventoPerigo proximo() {
        return eventos.isEmpty() ? null : eventos.first();
    }

    /**
     * Retira o próximo evento da agenda.
     *
     * @return próximo evento, ou null se não houver
     */
    public EventoPerigo retirarProximo() {
        return eventos.isEmpty() ? null : eventos.removeFirst();
    }

    public boolean isEmpty() { return eventos.isEmpty(); }
    public int size() { return eventos.size(); }

    @Override
    public Iterator<EventoPerigo> iterator() {
        return eventos.iterator();
    }

    /**
     * Aplica todos os eventos agendados para um dado turno, pela ordem da sequência,
     * e acrescenta a {@code sofridos} os que foram efetivamente aplicados e afetam
     * um caminho ligado ao local onde o jogador se encontra.
     *
     * <p>Um evento cujo caminho já não exista (por exemplo, bloqueado por um evento
     * anterior) é ignorado (enunciado, p. 3).</p>
     *
     * @param turno      turno atual
     * @param mapa       mapa onde aplicar os eventos
     * @param localAtual local onde o jogador está (para detetar eventos sofridos)
     * @param sofridos   lista do grupo onde acrescentar os eventos sofridos
     */
    public void aplicarDoTurno(int turno, MapaIlha mapa, Local localAtual,
                               UnorderedListADT<EventoPerigo> sofridos) {
        while (!eventos.isEmpty() && eventos.first().getTurno() == turno) {
            EventoPerigo e = eventos.removeFirst();
            Local origem = procurarLocal(mapa, e.getOrigemId());
            Local destino = procurarLocal(mapa, e.getDestinoId());
            if (origem == null || destino == null) {
                continue; // referência inválida: ignorar
            }
            boolean aplicado = aplicarEvento(mapa, e, origem, destino);
            if (aplicado && sofrido(e, localAtual)) {
                sofridos.addToRear(e);
            }
        }
    }

    private boolean aplicarEvento(MapaIlha mapa, EventoPerigo e, Local origem, Local destino) {
        switch (e.getTipo()) {
            case BLOQUEAR:
                return mapa.bloquearCaminho(origem, destino);
            case AUMENTAR_CUSTO:
                return mapa.aumentarCusto(origem, destino, e.getPercentagem());
            case CRIAR_CAMINHO:
                return mapa.criarCaminho(origem, destino, e.getCusto()) != null;
            default:
                return false;
        }
    }

    /**
     * Um evento é sofrido quando afeta um caminho ligado ao local onde o jogador
     * se encontra quando ocorre (enunciado, p. 4).
     */
    private boolean sofrido(EventoPerigo e, Local localAtual) {
        if (localAtual == null) {
            return false;
        }
        return localAtual.getId().equals(e.getOrigemId())
                || localAtual.getId().equals(e.getDestinoId());
    }

    private Local procurarLocal(MapaIlha mapa, String id) {
        Iterator<Local> it = mapa.getRede().iteratorBFS(mapa.getPartida());
        while (it.hasNext()) {
            Local l = it.next();
            if (l.getId().equals(id)) {
                return l;
            }
        }
        return null;
    }
}