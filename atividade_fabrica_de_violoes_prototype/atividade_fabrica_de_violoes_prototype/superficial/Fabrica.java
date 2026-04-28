package superficial;

import java.util.HashMap;

public class Fabrica {
    private HashMap<String, Violao> mapa = new HashMap<>();

    public Fabrica() {
        mapa.put("classico", new Violao(
                "Violão Clássico",
                new Caracteristicas("Nylon", "Leve", "Suave", "Iniciantes")
        ));

        mapa.put("folk", new Violao(
                "Violão Folk",
                new Caracteristicas("Aço", "Grande", "Encorpado", "Pop/Rock")
        ));
    }

    public Violao getViolao(String tipo) {
        return mapa.get(tipo).clone();
    }
}
