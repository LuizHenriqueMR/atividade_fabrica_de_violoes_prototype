package profunda;

public class Caracteristicas implements Cloneable {
    private String cordas;
    private String corpo;
    private String som;
    private String indicacao;

    public Caracteristicas(String cordas, String corpo, String som, String indicacao) {
        this.cordas = cordas;
        this.corpo = corpo;
        this.som = som;
        this.indicacao = indicacao;
    }

    public void setIndicacao(String indicacao) {
        this.indicacao = indicacao;
    }

    @Override
    public Caracteristicas clone() {
        try {
            return (Caracteristicas) super.clone();
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public String toString() {
        return "Cordas: " + cordas +
                "\nCorpo: " + corpo +
                "\nSom: " + som +
                "\nIndicação: " + indicacao;
    }
}
