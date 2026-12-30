package vulcao.estruturas;


public class ElementNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public ElementNotFoundException(String collection) {
        super("Element not found in " + collection + ".");
    }
}