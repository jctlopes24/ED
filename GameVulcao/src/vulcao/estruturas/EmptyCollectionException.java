package vulcao.estruturas;

/**
 * Lançada quando se tenta remover ou consultar um elemento de uma coleção vazia.
 */
public class EmptyCollectionException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * Cria a exceção.
     *
     * @param collection nome da coleção, para a mensagem
     */
    public EmptyCollectionException(String collection) {
        super("The " + collection + " is empty.");
    }
}