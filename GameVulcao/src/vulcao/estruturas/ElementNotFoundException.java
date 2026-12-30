package vulcao.estruturas;

/**
 * Lançada quando o elemento procurado não existe na coleção.
 */
public class ElementNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * Cria a exceção.
     *
     * @param collection nome da coleção, para a mensagem
     */
    public ElementNotFoundException(String collection) {
        super("Element not found in " + collection + ".");
    }
}