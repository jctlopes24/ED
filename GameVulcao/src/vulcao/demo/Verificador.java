package vulcao.demo;

/** Compara resultados esperados com obtidos nas classes de demonstração e conta as falhas. */
class Verificador {

    private int falhas = 0;

    /**
     * Compara um resultado e mostra OK ou FALHOU.
     *
     * @param descricao o que está a ser verificado
     * @param esperado  valor esperado
     * @param obtido    valor obtido
     */
    void verificar(String descricao, Object esperado, Object obtido) {
        boolean ok = esperado.equals(obtido);
        if (!ok) {
            falhas++;
        }
        System.out.println((ok ? "OK      " : "FALHOU  ") + descricao + ": " + obtido
                + (ok ? "" : " (esperado " + esperado + ")"));
    }

    /** Mostra o total de falhas e, se houver alguma, termina o programa com código 1. */
    void terminar() {
        System.out.println();
        System.out.println(falhas == 0 ? "Tudo OK." : "Falhas: " + falhas);
        if (falhas > 0) {
            System.exit(1);
        }
    }
}
