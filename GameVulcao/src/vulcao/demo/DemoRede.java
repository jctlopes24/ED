package vulcao.demo;

import java.util.Iterator;
import vulcao.estruturas.Network;

public class DemoRede {

    private static final Verificador V = new Verificador();

    private DemoRede() {
    }

    public static void main(String[] args) {
        Network<String> mapa = new Network<>();
        String[] locais = {"Praia", "Vila", "Caverna", "Floresta", "Penhasco", "Extração"};
        for (String local : locais) {
            mapa.addVertex(local);
        }
        mapa.addEdge("Praia", "Vila", 3);
        mapa.addEdge("Praia", "Floresta", 4);
        mapa.addEdge("Vila", "Caverna", 5);
        mapa.addEdge("Vila", "Floresta", 2);
        mapa.addEdge("Caverna", "Extração", 4);
        mapa.addEdge("Floresta", "Penhasco", 2);
        mapa.addEdge("Penhasco", "Extração", 3);

        System.out.println("-- Travessias");
        V.verificar("ligado", true, mapa.isConnected());
        V.verificar("BFS", "Praia Vila Floresta Caverna Penhasco Extração",
                juntar(mapa.iteratorBFS("Praia")));
        V.verificar("DFS", "Praia Vila Caverna Extração Penhasco Floresta",
                juntar(mapa.iteratorDFS("Praia")));

        System.out.println("-- Caminho de menor custo");
        V.verificar("custo", 9.0, mapa.shortestPathWeight("Praia", "Extração"));
        V.verificar("caminho", "Praia Floresta Penhasco Extração",
                juntar(mapa.iteratorShortestPath("Praia", "Extração")));

        System.out.println("-- O mapa muda");
        mapa.removeEdge("Floresta", "Penhasco");
        V.verificar("custo com bloqueio", 12.0, mapa.shortestPathWeight("Praia", "Extração"));
        mapa.addEdge("Vila", "Extração", 1);
        V.verificar("custo com atalho", 4.0, mapa.shortestPathWeight("Praia", "Extração"));
        mapa.addEdge("Vila", "Extração", 20);
        V.verificar("custo aumentado", 12.0, mapa.shortestPathWeight("Praia", "Extração"));

        mapa.removeVertex("Vila");
        V.verificar("tamanho", 5, mapa.size());
        V.verificar("pesos mantêm-se", 4.0, mapa.getEdgeWeight("Caverna", "Extração"));
        V.terminar();
    }

    private static String juntar(Iterator<String> iterator) {
        StringBuilder texto = new StringBuilder();
        while (iterator.hasNext()) {
            texto.append(iterator.next()).append(' ');
        }
        return texto.toString().trim();
    }
}