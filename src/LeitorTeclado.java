import java.util.Scanner;

public class LeitorTeclado {
    private static Scanner sc = new Scanner(System.in);

    public static int lerInt() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, digite um número válido:");
            }
        }
    }

    public static String lerString() {
        return sc.nextLine();
    }
}