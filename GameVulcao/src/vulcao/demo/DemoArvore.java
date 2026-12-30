package vulcao.demo;

import java.util.Iterator;

import vulcao.estruturas.ArrayBinaryTree;
import vulcao.estruturas.ElementNotFoundException;
import vulcao.estruturas.EmptyCollectionException;

/** Demonstra a utilização da árvore binária em array e verifica os resultados. */
public class DemoArvore {

    private static final Verificador V = new Verificador();

    /** Classe só com métodos estáticos. */
    private DemoArvore() {
    }

    /**
     * Executa a demonstração.
     *
     * @param args não usado
     */
    public static void main(String[] args) {
        demoTravessias();
        demoPesquisa();
        demoVaziaERaiz();
        demoCapacidade();
        V.terminar();
    }

    /** Usa a árvore de exemplo da Aula 9 (slides 25 a 33). */
    private static void demoTravessias() {
        System.out.println("-- Travessias");
        ArvorePreenchida<String> arvore = criarExemplo();
        V.verificar("pré-ordem", "ABDEC", juntar(arvore.iteratorPreOrder()));
        V.verificar("em-ordem", "DBEAC", juntar(arvore.iteratorInOrder()));
        V.verificar("pós-ordem", "DEBCA", juntar(arvore.iteratorPostOrder()));
        V.verificar("nível-ordem", "ABCDE", juntar(arvore.iteratorLevelOrder()));
        V.verificar("toString", "[A, B, C, D, E]", arvore.toString());
    }

    private static void demoPesquisa() {
        System.out.println("-- Pesquisa");
        ArvorePreenchida<String> arvore = criarExemplo();
        V.verificar("raiz", "A", arvore.getRoot());
        V.verificar("tamanho", 5, arvore.size());
        V.verificar("contains existente", true, arvore.contains("E"));
        V.verificar("contains inexistente", false, arvore.contains("Z"));
        V.verificar("find", "D", arvore.find("D"));
        boolean lancou = false;
        try {
            arvore.find("Z");
        } catch (ElementNotFoundException e) {
            lancou = true;
        }
        V.verificar("find inexistente lança exceção", true, lancou);
    }

    private static void demoVaziaERaiz() {
        System.out.println("-- Árvore vazia e só com raiz");
        ArrayBinaryTree<String> vazia = new ArrayBinaryTree<>();
        V.verificar("vazia", true, vazia.isEmpty());
        V.verificar("travessia da vazia", "[]", vazia.toString());
        V.verificar("contains na vazia", false, vazia.contains("A"));
        boolean lancou = false;
        try {
            vazia.getRoot();
        } catch (EmptyCollectionException e) {
            lancou = true;
        }
        V.verificar("raiz da vazia lança exceção", true, lancou);

        ArrayBinaryTree<String> raiz = new ArrayBinaryTree<>("A");
        V.verificar("só com raiz", "[A]", raiz.toString());
        V.verificar("tamanho", 1, raiz.size());
    }

    private static void demoCapacidade() {
        System.out.println("-- Capacidade");
        ArvorePreenchida<Integer> arvore = new ArvorePreenchida<>();
        for (int i = 0; i < 120; i++) {
            arvore.acrescentar(i);
        }
        V.verificar("tamanho depois de crescer", 120, arvore.size());
        int esperado = 0;
        Iterator<Integer> it = arvore.iteratorLevelOrder();
        while (it.hasNext() && it.next() == esperado) {
            esperado++;
        }
        V.verificar("elementos mantêm a ordem", 120, esperado);
        V.verificar("encontra o último", 119, arvore.find(119));
    }

    private static ArvorePreenchida<String> criarExemplo() {
        ArvorePreenchida<String> arvore = new ArvorePreenchida<>();
        arvore.acrescentar("A");
        arvore.acrescentar("B");
        arvore.acrescentar("C");
        arvore.acrescentar("D");
        arvore.acrescentar("E");
        return arvore;
    }

    private static String juntar(Iterator<String> it) {
        StringBuilder sb = new StringBuilder();
        while (it.hasNext()) {
            sb.append(it.next());
        }
        return sb.toString();
    }

    /**
     * A árvore binária não tem operação para adicionar, por isso a demonstração usa esta
     * subclasse, que preenche a posição livre seguinte.
     */
    private static class ArvorePreenchida<T> extends ArrayBinaryTree<T> {

        void acrescentar(T element) {
            if (count == tree.length) {
                expandCapacity();
            }
            tree[count] = element;
            count++;
        }
    }
}
