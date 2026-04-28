package superficial;

public class Violao implements Cloneable {
    private String tipo;
    private Caracteristicas caracteristicas;

    public Violao(String tipo, Caracteristicas caracteristicas) {
        this.tipo = tipo;
        this.caracteristicas = caracteristicas;
    }

    public Caracteristicas getCaracteristicas() {
        return caracteristicas;
    }

    @Override
    public Violao clone() {
        try {
            return (Violao) super.clone();
        } catch (Exception e) {
            return null;
        }
    }

    public void exibir() {
        System.out.println("Tipo: " + tipo);
        System.out.println(caracteristicas);
        System.out.println("-------------------");
    }
}
