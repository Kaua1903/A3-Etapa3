import java.util.*;

public class Jogo {
    private List<Universo> universos;
    private int universosSalvos;
    private int erros;
    private Scanner scanner;
    private Random random;
    private List<String> universosConcluidos;
    private Jogador jogadorAtual;
    private Ranking ranking;
    private List<Jogador> jogadores;

    public Jogo() {
        this.universos = new ArrayList<>();
        this.universosSalvos = 0;
        this.erros = 0;
        this.scanner = new Scanner(System.in);
        this.random = new Random();
        this.universosConcluidos = new ArrayList<>();
        this.jogadores = Persistencia.carregarJogadores();
        this.ranking = Persistencia.carregarRanking();
        carregarUniversos();
    }

    private void mostrarMenuInicial() {
        System.out.println("===|| O Fim da Casa das Ideias ||===");
        System.out.println("1. Jogar");
        System.out.println("2. Instruções");
        System.out.println("3. Ranking");
        System.out.println("4. Cadastrar Jogador");
        System.out.println("5. Sair");
        System.out.print("Escolha: ");

        int opcao = scanner.nextInt();
        scanner.nextLine();

        switch (opcao) {
            case 1:
                autenticarJogador();
                break;
            case 2:
                mostrarInstrucoes();
                break;
            case 3:
                ranking.exibirRanking();
                mostrarMenuInicial();
                break;
            case 4:
                cadastrarJogador();
                break;
            case 5:
                System.out.println("Excelsior!");
                System.exit(0);
            default:
                System.out.println("Opção inválida!");
                mostrarMenuInicial();
        }
    }

    private void cadastrarJogador() {
        System.out.println("\n=== CADASTRO DE JOGADOR ===");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Nome de usuário: ");
        String usuario = scanner.nextLine();

        System.out.print("E-mail: ");
        String email = scanner.nextLine();

        System.out.print("Código de acesso: ");
        String codigoAcesso = scanner.nextLine();

        Jogador novoJogador = new Jogador(nome, usuario, email, codigoAcesso);
        jogadores.add(novoJogador);
        ranking.adicionarJogador(novoJogador);

        Persistencia.salvarJogadores(jogadores);
        Persistencia.salvarRanking(ranking);

        System.out.println("\nJogador cadastrado com sucesso!");
        mostrarMenuInicial();
    }

    private void autenticarJogador() {
        System.out.println("\n=== AUTENTICAÇÃO ===");
        System.out.print("Nome de usuário: ");
        String usuario = scanner.nextLine();

        System.out.print("Código de acesso: ");
        String codigoAcesso = scanner.nextLine();

        for (Jogador jogador : jogadores) {
            if (jogador.getUsuario().equals(usuario) && jogador.getCodigoAcesso().equals(codigoAcesso)) {
                jogadorAtual = jogador;
                jogar();
                return;
            }
        }

        System.out.println("\nUsuário ou código de acesso inválido!");
        mostrarMenuInicial();
    }

    private void mostrarInstrucoes() {
        System.out.println("\n=== INSTRUÇÕES ===");
        System.out.println("1. Você precisa salvar 3 universos Marvel");
        System.out.println("2. Cada universo tem 3 perguntas");
        System.out.println("3. Erros demais levarão ao colapso da realidade");
        System.out.println("4. Use números para responder e Enter para confirmar");
        System.out.println("\nPressione Enter para voltar...");
        scanner.nextLine();
        mostrarMenuInicial();
    }

    private void carregarUniversos() {
        // Universo 1 - Terra-616 (Tema: Variáveis e Tipos - Capítulo 3)
        List<Pergunta> perguntasTerra616 = new ArrayList<>();
        perguntasTerra616.add(new Pergunta(
                "Qual comando declara uma variável inteira em Java? (Capítulo 3, pág. 45)",
                List.of("int x;", "var x = 0;", "Integer x = new Integer();"),
                0,
                "Java"
        ));
        perguntasTerra616.add(new Pergunta(
                "Qual destes NÃO é um tipo primitivo em Java? (Capítulo 3, pág. 48)",
                List.of("String", "int", "double"),
                0,
                "Java"
        ));
        perguntasTerra616.add(new Pergunta(
                "Quem é o rei de Wakanda?",
                List.of("Tony Stark", "T'Challa", "Namor"),
                1,
                "Marvel"
        ));
        perguntasTerra616.add(new Pergunta(
                "Complete o loop para imprimir 'S.H.I.E.L.D' 3 vezes:\nfor (int i=0; i < __; i++) (Capítulo 4, pág. 72)",
                List.of("1", "2", "3"),
                2,
                "Codigo"
        ));
        perguntasTerra616.add(new Pergunta(
                "Qual editor foi responsável pela Era de Ouro da Marvel nos anos 1960?",
                List.of("Stan Lee", "Jim Shooter", "Joe Quesada"),
                0,
                "Marvel"
        ));
        universos.add(new Universo("Terra-616 (Variáveis e Tipos)", perguntasTerra616));

        // Universo 2 - Wakanda (Tema: Estruturas de Controle - Capítulo 4)
        List<Pergunta> perguntasWakanda = new ArrayList<>();
        perguntasWakanda.add(new Pergunta(
                "Qual método é o ponto de entrada em Java? (Capítulo 4, pág. 68)",
                List.of("public static void main(String[] args)", "public void start()", "public static int init()"),
                0,
                "Java"
        ));
        perguntasWakanda.add(new Pergunta(
                "Qual metal compõe o traje do Pantera Negra?",
                List.of("Adamantium", "Vibranium", "Ferro"),
                1,
                "Marvel"
        ));
        perguntasWakanda.add(new Pergunta(
                "Qual estrutura NÃO existe em Java? (Capítulo 4, pág. 75)",
                List.of("switch-case", "do-while", "until"),
                2,
                "Java"
        ));
        perguntasWakanda.add(new Pergunta(
                "Qual personagem foi o primeiro Pantera Negra?",
                List.of("T'Chaka", "T'Challa", "Killmonger"),
                0,
                "Marvel"
        ));
        perguntasWakanda.add(new Pergunta(
                "Complete o if:\nif (heroi.equals(__)) { atacar(); } (Capítulo 4, pág. 80)",
                List.of("\"Hulk\"", "\"Pantera Negra\"", "\"Homem-Aranha\""),
                1,
                "Codigo"
        ));
        universos.add(new Universo("Wakanda (Estruturas de Controle)", perguntasWakanda));

        // Universo 3 - Asgard (Tema: Métodos - Capítulo 6)
        List<Pergunta> perguntasAsgard = new ArrayList<>();
        perguntasAsgard.add(new Pergunta(
                "Como se declara um método que retorna um int e recebe um parâmetro String? (Capítulo 6, pág. 112)",
                List.of("public int metodo(String s)",
                        "void metodo(String s)",
                        "String metodo(int x)"),
                0,
                "Java"
        ));
        perguntasAsgard.add(new Pergunta(
                "Qual destes é o deus nórdico da sabedoria e da guerra na Marvel?",
                List.of("Loki", "Thor", "Odin"),
                2,
                "Marvel"
        ));
        perguntasAsgard.add(new Pergunta(
                "O que significa 'void' na declaração de um método? (Capítulo 6, pág. 115)",
                List.of("Que não retorna valor",
                        "Que retorna um valor vazio",
                        "Que pode retornar qualquer tipo"),
                0,
                "Java"
        ));
        perguntasAsgard.add(new Pergunta(
                "Complete o método para calcular o poder de Thor:\npublic int calcularPoder(int forca, int __) { return forca * magia; } (Capítulo 6, pág. 120)",
                List.of("Energia", "Magia", "Raio"),
                1,
                "Codigo"
        ));
        perguntasAsgard.add(new Pergunta(
                "Qual é o nome da arma mítica de Thor?",
                List.of("Gungnir", "Mjolnir", "Stormbreaker"),
                1,
                "Marvel"
        ));
        universos.add(new Universo("Asgard (Métodos)", perguntasAsgard));

        // Universo 4 - Xandar (Tema: Arrays - Capítulo 7)
        List<Pergunta> perguntasXandar = new ArrayList<>();
        perguntasXandar.add(new Pergunta(
                "Como se declara um array de inteiros com 5 posições? (Capítulo 7, pág. 135)",
                List.of("int[] array = new int[5]",
                        "Array int = new Array(5)",
                        "int array[5]"),
                0,
                "Java"
        ));
        perguntasXandar.add(new Pergunta(
                "Qual grupo intergaláctico de proteção tem sede em Xandar?",
                List.of("Vingadores", "Guardiões da Galáxia", "Tropa Nova"),
                2,
                "Marvel"
        ));
        perguntasXandar.add(new Pergunta(
                "Qual é o índice do primeiro elemento em um array? (Capítulo 7, pág. 137)",
                List.of("0", "1", "Depende da declaração"),
                0,
                "Java"
        ));
        perguntasXandar.add(new Pergunta(
                "Complete o código para somar os poderes dos Guardiões:\nint[] poderes = {10, 20, 30};\nint total = 0;\nfor (int poder : __) { total += poder; } (Capítulo 7, pág. 142)",
                List.of("Poderes", "Guardioes", "Array"),
                0,
                "Codigo"
        ));
        perguntasXandar.add(new Pergunta(
                "Quem é o líder dos Guardiões da Galáxia?",
                List.of("Groot", "Rocket Raccoon", "Senhor das Estrelas"),
                2,
                "Marvel"
        ));
        universos.add(new Universo("Xandar (Arrays)", perguntasXandar));

        // Universo 5 - Knowhere (Tema: POO - Capítulo 8)
        List<Pergunta> perguntasKnowhere = new ArrayList<>();
        perguntasKnowhere.add(new Pergunta(
                "Qual palavra-chave cria uma classe em Java? (Capítulo 8, pág. 155)",
                List.of("Class", "New", "Object"),
                0,
                "Java"
        ));
        perguntasKnowhere.add(new Pergunta(
                "Knowhere é a cabeça decapitada de qual ser cósmico?",
                List.of("Ego", "Celestial", "Galactus"),
                1,
                "Marvel"
        ));
        perguntasKnowhere.add(new Pergunta(
                "O que é encapsulamento em POO? (Capítulo 8, pág. 162)",
                List.of("Esconder detalhes internos de uma classe",
                        "Criar muitas classes pequenas",
                        "Herdar métodos de superclasses"),
                0,
                "Java"
        ));
        perguntasKnowhere.add(new Pergunta(
                "Complete a classe Guardião:\npublic class Guardiao {\n   private String nome;\n   public __(String nome) { this.nome = nome; }\n} (Capítulo 8, pág. 168)",
                List.of("Guardiao", "Constructor", "Void"),
                0,
                "Codigo"
        ));
        perguntasKnowhere.add(new Pergunta(
                "Qual personagem coleta partes de corpos cósmicos em Knowhere?",
                List.of("Colecionador", "Grande Mestre", "O Ancião"),
                0,
                "Marvel"
        ));
        universos.add(new Universo("Knowhere (POO)", perguntasKnowhere));
    }

    private List<Pergunta> sortearPerguntas(List<Pergunta> todasPerguntas) {
        Collections.shuffle(todasPerguntas, random);
        return todasPerguntas.subList(0, 3);
    }

    private void jogar() {
        System.out.println("\nDr. Estranho: Para salvar a Casa das Ideias, responda corretamente!");

        for (Universo universo : universos) {
            if (erros >= 3 || universosSalvos >= 3) break;

            if (universosConcluidos.contains(universo.getNome())) {
                continue;
            }

            System.out.println("\n=== " + universo.getNome() + " ===");

            List<Pergunta> perguntasSorteadas = sortearPerguntas(universo.getPerguntas());
            boolean universoSalvo = true;

            for (Pergunta pergunta : perguntasSorteadas) {
                if (!fazerPergunta(pergunta)) {
                    universoSalvo = false;
                    erros++;
                    break;
                }
            }

            if (universoSalvo) {
                universosSalvos++;
                universosConcluidos.add(universo.getNome());
                System.out.println("\n\u001B[32mUniverso " + universo.getNome() + " restaurado!\u001B[0m");

                if (universosSalvos == 2) {
                    System.out.println("\u001B[33mAlerta: Falta apenas 1 universo para salvar a Casa das Ideias!\u001B[0m");
                }
                mostrarUniversosConcluidos();
            }
        }
        verificarFimDoJogo();
    }

    private void mostrarUniversosConcluidos() {
        System.out.println("\n=== Universos Salvos ===");
        if (universosConcluidos.isEmpty()) {
            System.out.println("Nenhum universo salvo ainda!");
        } else {
            for (String universo : universosConcluidos) {
                System.out.println("✓ " + universo);
            }
        }
        System.out.println("=======================");
    }

    private boolean fazerPergunta(Pergunta pergunta) {
        System.out.println("\n" + pergunta.getEnunciado());
        List<String> opcoes = pergunta.getOpcoes();

        // Sempre mostra as opções, independentemente do tipo
        for (int i = 0; i < opcoes.size(); i++) {
            System.out.println((i + 1) + ". " + opcoes.get(i));
        }
        System.out.println("Escolha (1-" + opcoes.size() + "): ");

        int resposta = LeitorTeclado.lerInt() - 1;
        boolean acertou = pergunta.verificarResposta(resposta);

        if (acertou) {
            System.out.println("\u001B[32mCorreto!\u001B[0m");
        } else {
            System.out.println("\u001B[31mErrado! Thanos eliminou esta realidade...\u001B[0m");
            Utils.mostrarAsciiArt("thanos");
        }
        return acertou;
    }

    private void verificarFimDoJogo() {
        int pontuacao = universosSalvos * 100 - erros * 30;

        if (universosSalvos >= 3) {
            System.out.println("\n\u001B[36m=== VITÓRIA ===\u001B[0m");
            Utils.mostrarAsciiArt("dr. estranho");
            System.out.println("Você restaurou " + universosSalvos + " universos!");
            System.out.println("Pontuação: " + pontuacao);
            System.out.println("Excelsior!");
        } else {
            System.out.println("\n\u001B[31m=== GAME OVER ===\u001B[0m");
            System.out.println("Thanos destruiu a Casa das Ideias!");
            System.out.println("Erros cometidos: " + erros);
            System.out.println("Pontuação: " + pontuacao);
        }

        if (jogadorAtual != null) {
            ranking.atualizarPontuacao(jogadorAtual, pontuacao);
            Persistencia.salvarRanking(ranking);
        }

        System.out.println("\nDeseja jogar novamente? (S/N)");
        String resposta = scanner.nextLine();

        if (resposta.equalsIgnoreCase("S")) {
            reiniciarJogo();
        } else {
            mostrarMenuInicial();
        }
    }

    private void reiniciarJogo() {
        this.universosSalvos = 0;
        this.erros = 0;
        this.universosConcluidos.clear();
        jogar();
    }

    public void iniciar() {
        mostrarMenuInicial();
    }
}