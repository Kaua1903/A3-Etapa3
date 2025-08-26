public class Utils {
    public static void mostrarAsciiArt(String personagem) {
        switch (personagem.toLowerCase()) {
            case "thanos":
                System.out.println("⠀⠀⠀⠀⢀⣤⣤⡀");
                System.out.println("Thanos: Tudo que existe, voltará ao nada...");
                break;
            case "dr. estranho":
                System.out.println("╰(°▽°)╯✨ Dr. Estranho aparece em um portal místico!");
                break;
        }
    }

    public static void mostrarMensagemColorida(String texto, String cor) {
        String codigo;
        switch (cor.toLowerCase()) {
            case "vermelho": codigo = "\u001B[31m"; break;
            case "verde": codigo = "\u001B[32m"; break;
            case "amarelo": codigo = "\u001B[33m"; break;
            case "azul": codigo = "\u001B[34m"; break;
            case "ciano": codigo = "\u001B[36m"; break;
            default: codigo = ""; break;
        }
        System.out.println(codigo + texto + "\u001B[0m");
    }

    public static void limparTela() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}