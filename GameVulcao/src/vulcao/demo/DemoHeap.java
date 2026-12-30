package vulcao.demo;

import vulcao.estruturas.ArrayHeap;
import vulcao.estruturas.EmptyCollectionException;
import vulcao.estruturas.HeapADT;
import vulcao.modelo.Sobrevivente;

/** Demonstra a utilização da minheap em array e verifica os resultados. */
public class DemoHeap {

    private static final Verificador V = new Verificador();

    /** Classe só com métodos estáticos. */
    private DemoHeap() {
    }

    /**
     * Executa a demonstração.
     *
     * @param args não usado
     */
    public static void main(String[] args) {
        demoApontamentos();
        demoOrdemDeSaida();
        demoVazia();
        demoMuitosElementos();
        demoSobreviventes();
        V.terminar();
    }

    /** Usa os exemplos do CAP14 (14.4 e 14.5). */
    private static void demoApontamentos() {
        System.out.println("-- Exemplos do CAP14");
        HeapADT<Integer> heap = criar(3, 5, 4, 8, 7, 9);
        V.verificar("heap inicial", "[3, 5, 4, 8, 7, 9]", heap.toString());
        heap.addElement(2);
        V.verificar("inserir 2", "[2, 5, 3, 8, 7, 9, 4]", heap.toString());

        heap = criar(3, 5, 4, 8, 7, 9);
        V.verificar("removeMin", 3, heap.removeMin());
        V.verificar("depois de remover", "[4, 5, 9, 8, 7]", heap.toString());
    }

    private static void demoOrdemDeSaida() {
        System.out.println("-- Ordem de saída");
        HeapADT<Integer> heap = criar(7, 5, 6, 3, 8, 1, 5);
        V.verificar("findMin", 1, heap.findMin());
        V.verificar("findMin não remove", 7, heap.size());
        V.verificar("saem por ordem, com repetidos", "1 3 5 5 6 7 8 ", esvaziar(heap));
        V.verificar("fica vazia", true, heap.isEmpty());
        heap.addElement(4);
        V.verificar("volta a aceitar elementos", 4, heap.findMin());
    }

    private static void demoVazia() {
        System.out.println("-- Heap vazia");
        HeapADT<Integer> heap = new ArrayHeap<>();
        boolean lancou = false;
        try {
            heap.removeMin();
        } catch (EmptyCollectionException e) {
            lancou = true;
        }
        V.verificar("removeMin lança exceção", true, lancou);
        lancou = false;
        try {
            heap.findMin();
        } catch (EmptyCollectionException e) {
            lancou = true;
        }
        V.verificar("findMin lança exceção", true, lancou);
    }

    /**
     * Testa todos os tamanhos até 120, incluindo array quase cheio (50 posições) e expandido.
     * Com 101 primo, i * 37 % 101 baralha os valores.
     */
    private static void demoMuitosElementos() {
        System.out.println("-- Muitos elementos");
        int errados = 0;
        for (int n = 1; n <= 120; n++) {
            HeapADT<Integer> heap = new ArrayHeap<>();
            for (int i = 0; i < n; i++) {
                heap.addElement(i * 37 % 101);
            }
            int anterior = heap.removeMin();
            int removidos = 1;
            while (!heap.isEmpty()) {
                int atual = heap.removeMin();
                if (atual < anterior) {
                    errados++;
                }
                anterior = atual;
                removidos++;
            }
            if (removidos != n) {
                errados++;
            }
        }
        V.verificar("erros de ordem em 120 tamanhos", 0, errados);
    }

    /** Cenário do jogo: o sobrevivente com menos turnos restantes sai primeiro. */
    private static void demoSobreviventes() {
        System.out.println("-- Sobreviventes por urgência");
        HeapADT<Sobrevivente> heap = new ArrayHeap<>();
        heap.addElement(new Sobrevivente("s1", "Ana", 10, 8));
        heap.addElement(new Sobrevivente("s2", "Rui", 5, 3));
        heap.addElement(new Sobrevivente("s3", "Eva", 20, 5));
        V.verificar("1.º mais urgente", "Rui", heap.removeMin().getNome());
        V.verificar("2.º mais urgente", "Eva", heap.removeMin().getNome());
        V.verificar("3.º mais urgente", "Ana", heap.removeMin().getNome());
    }

    private static HeapADT<Integer> criar(int... valores) {
        HeapADT<Integer> heap = new ArrayHeap<>();
        for (int valor : valores) {
            heap.addElement(valor);
        }
        return heap;
    }

    private static String esvaziar(HeapADT<Integer> heap) {
        StringBuilder sb = new StringBuilder();
        while (!heap.isEmpty()) {
            sb.append(heap.removeMin()).append(' ');
        }
        return sb.toString();
    }
}
