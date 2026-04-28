package superficial;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Fabrica fabrica = new Fabrica();

        System.out.println("=== SUPERFICIAL ===");
        System.out.println("classico | folk");

        String tipo = sc.nextLine();

        Violao v1 = fabrica.getViolao(tipo);
        Violao v2 = v1.clone();

        v2.getCaracteristicas().setIndicacao("Alterado no clone");

        System.out.println("\nOriginal:");
        v1.exibir();

        System.out.println("Clone:");
        v2.exibir();

        sc.close();
    }
}
