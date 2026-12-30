package vulcao.demo;

class Verificador {

    private int falhas = 0;

    void verificar(String descricao, Object esperado, Object obtido) {
        boolean ok = esperado.equals(obtido);
        if (!ok) {
            falhas++;
        }
        System.out.println((ok ? "OK      " : "FALHOU  ") + descricao + ": " + obtido
                + (ok ? "" : " (esperado " + esperado + ")"));
    }

    void terminar() {
        System.out.println();
        System.out.println(falhas == 0 ? "Tudo OK." : "Falhas: " + falhas);
        if (falhas > 0) {
            System.exit(1);
        }
    }
}
