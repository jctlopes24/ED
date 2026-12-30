package vulcao.modelo;

//Efeitos possíveis de um evento de perigo sobre um caminho do mapa. 

public enum TipoEvento {

    /** Bloqueia o caminho permanentemente. */
    BLOQUEAR,

    /** Aumenta o custo do caminho numa percentagem. */
    AUMENTAR_CUSTO,

    /** Cria um caminho entre dois locais que antes não estavam ligados. */
    CRIAR_CAMINHO
}