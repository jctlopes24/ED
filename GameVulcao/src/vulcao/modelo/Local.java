package vulcao.modelo;

import vulcao.estruturas.DoubleLinkedUnorderedList;
import vulcao.estruturas.UnorderedListADT;

/**
 * Um local da ilha. É um vértice do grafo do mapa.
 *
 * <p>Os sobreviventes e os recursos presentes guardam-se em listas não ordenadas
 * do grupo ({@link DoubleLinkedUnorderedList}). Dois locais são iguais se tiverem o mesmo identificador.</p>
 */
public class Local {

    private final String id;
    private final String descricao;
    private final UnorderedListADT<Sobrevivente> sobreviventes;
    private final UnorderedListADT<Recurso> recursos;

    /**
     * Cria um local sem sobreviventes nem recursos.
     *
     * @param id        identificador único (por exemplo, "Praia")
     * @param descricao descrição para mostrar ao utilizador
     * @throws IllegalArgumentException se o identificador for vazio
     */
    public Local(String id, String descricao) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("O identificador do local é obrigatório.");
        }
        this.id = id;
        this.descricao = (descricao == null) ? "" : descricao;
        this.sobreviventes = new DoubleLinkedUnorderedList<>();
        this.recursos = new DoubleLinkedUnorderedList<>();
    }

    /**
     * Identificador único.
     *
     * @return identificador único
     */
    public String getId() {
        return id;
    }

    /**
     * Descrição para mostrar ao utilizador.
     *
     * @return descrição para mostrar ao utilizador
     */
    public String getDescricao() {
        return descricao;
    }

    /**
     * Sobreviventes presentes neste local (inclui os que já foram resgatados ou perdidos;
     * quem os usa filtra por {@link Sobrevivente#estaDisponivel(int)}).
     *
     * @return lista de sobreviventes
     */
    public UnorderedListADT<Sobrevivente> getSobreviventes() {
        return sobreviventes;
    }

    /**
     * Recursos ainda por apanhar neste local.
     *
     * @return lista de recursos
     */
    public UnorderedListADT<Recurso> getRecursos() {
        return recursos;
    }

    /**
     * Acrescenta um sobrevivente ao local.
     *
     * @param sobrevivente sobrevivente a acrescentar
     */
    public void adicionarSobrevivente(Sobrevivente sobrevivente) {
        sobreviventes.addToRear(sobrevivente);
    }

    /**
     * Acrescenta um recurso ao local.
     *
     * @param recurso recurso a acrescentar
     */
    public void adicionarRecurso(Recurso recurso) {
        recursos.addToRear(recurso);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Local)) return false;
        return id.equals(((Local) o).id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        return id;
    }
}