import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);
    private static ShakHub shakHub = new ShakHub();

    public static void main(String[] args) {
        int opcao;

        do {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opcao: ");

            switch (opcao) {
                case 1:
                    cadastrarInvestidor();
                    break;
                case 2:
                    cadastrarStartup();
                    break;
                case 3:
                    adicionarPitch();
                    break;
                case 4:
                    adicionarInvestimento();
                    break;
                case 5:
                    consultarStartup();
                    break;
                case 6:
                    consultarInvestidores();
                    break;
                case 7:
                    consultarInvestimentos();
                    break;
                case 8:
                    calcularValuation();
                    break;
                case 9:
                    exibirRankingStartups();
                    break;
                case 10:
                    exibirIndiceUnicornizacao();
                    break;
                case 0:
                    System.out.println("Encerrando o Shark Hub. Ate a proxima!");
                    break;
                default:
                    System.out.println("Opcao invalida. Tente novamente.");
            }

            System.out.println();
        } while (opcao != 0);

        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("   SHARK HUB    ");
        System.out.println("1  - Cadastrar Investidor");
        System.out.println("2  - Cadastrar Startup");
        System.out.println("3  - Adicionar Pitch");
        System.out.println("4  - Adicionar Investimento");
        System.out.println("5  - Consultar Startup");
        System.out.println("6  - Consultar Investidores");
        System.out.println("7  - Consultar Investimentos");
        System.out.println("8  - Calcular Valuation");
        System.out.println("9  - Exibir Ranking de Startups");
        System.out.println("10 - Exibir Indice de Unicornizacao");
        System.out.println("0  - Sair");
    }


    // OPCAO 1 - CADASTRAR INVESTIDOR

    private static void cadastrarInvestidor() {
        System.out.println("\n   Cadastro de Investidor ");
        String nome = lerTexto("Nome: ");
        String email = lerTexto("E-mail: ");

        String resultado = shakHub.cadastrarInvestidor(nome, email);
        System.out.println(resultado);
    }

    // OPCAO 2 - CADASTRAR STARTUP

    private static void cadastrarStartup() {
        System.out.println("\n   Cadastro de Startup ");

        if (shakHub.getTotalInvestidores() == 0) {
            System.out.println("Erro: nenhum investidor cadastrado. Cadastre um investidor primeiro.");
            return;
        }

        String nome = lerTexto("Nome da startup: ");
        String segmento = lerTexto("Segmento de atuacao: ");
        String dataFundacao = lerTexto("Data de fundacao (dd/MM/yyyy): ");

        listarInvestidoresResumido();
        int idInvestidor = lerInteiro("ID do investidor principal: ");

        String resultado = shakHub.cadastrarStartup(nome, segmento, dataFundacao, idInvestidor);
        System.out.println(resultado);
    }


    // OPCAO 3 - ADICIONAR PITCH

    private static void adicionarPitch() {
        System.out.println("\n   Adicionar Pitch ");

        if (shakHub.getTotalStartups() == 0) {
            System.out.println("Erro: nenhuma startup cadastrada.");
            return;
        }

        listarStartupsResumido();
        int idStartup = lerInteiro("ID da startup: ");
        String titulo = lerTexto("Titulo do pitch: ");
        double notaInovacao = lerDouble("Nota de inovacao (0 a 10): ");
        double notaMercado = lerDouble("Nota de potencial de mercado (0 a 10): ");

        String resultado = shakHub.adicionarPitch(idStartup, titulo, notaInovacao, notaMercado);
        System.out.println(resultado);
    }


    // OPCAO 4 - ADICIONAR INVESTIMENTO


    private static void adicionarInvestimento() {
        System.out.println("\n   Adicionar Investimento ");

        if (shakHub.getTotalStartups() == 0) {
            System.out.println("Erro: nenhuma startup cadastrada.");
            return;
        }
        if (shakHub.getTotalInvestidores() == 0) {
            System.out.println("Erro: nenhum investidor cadastrado.");
            return;
        }

        listarStartupsResumido();
        int idStartup = lerInteiro("ID da startup: ");

        listarInvestidoresResumido();
        int idInvestidor = lerInteiro("ID do investidor: ");

        double valor = lerDouble("Valor investido (R$): ");
        double percentual = lerDouble("Percentual de participacao adquirida (%): ");

        String resultado = shakHub.adicionarInvestimento(idStartup, idInvestidor, valor, percentual);
        System.out.println(resultado);
    }

    // OPCAO 5 - CONSULTAR STARTUP

    private static void consultarStartup() {
        System.out.println("\n--- Consultar Startup ---");

        if (shakHub.getTotalStartups() == 0) {
            System.out.println("Nenhuma startup cadastrada.");
            return;
        }

        listarStartupsResumido();
        int idStartup = lerInteiro("ID da startup: ");

        Startup startup = shakHub.buscarStartupPorId(idStartup);
        if (startup == null) {
            System.out.println("Erro: startup nao encontrada.");
            return;
        }

        System.out.println("\n   Dados da Startup ");
        System.out.println("ID: " + startup.getId());
        System.out.println("Nome: " + startup.getNome());
        System.out.println("Segmento: " + startup.getSegmento());
        System.out.println("Data de fundacao: " + startup.getDataFundacao());
        System.out.println("Tempo de existencia: " + startup.calcularTempoExistencia());

        System.out.println("\nInvestidor responsavel:");
        if (startup.getInvestidor() != null) {
            System.out.println("  " + startup.getInvestidor());
        } else {
            System.out.println("  Nenhum investidor associado.");
        }

        System.out.println("\nPitches cadastrados:");
        if (startup.getTotalPitches() == 0) {
            System.out.println("  Nenhum pitch cadastrado.");
        } else {
            Pitch[] pitches = startup.getPitches();
            for (int i = 0; i < startup.getTotalPitches(); i++) {
                System.out.println("  " + pitches[i]);
            }
        }

        System.out.println("\nInvestimentos realizados:");
        if (startup.getTotalInvestimentos() == 0) {
            System.out.println("  Nenhum investimento realizado.");
        } else {
            Investimento[] investimentos = startup.getInvestimentos();
            for (int i = 0; i < startup.getTotalInvestimentos(); i++) {
                System.out.println("  " + investimentos[i]);
            }
        }
    }


    // OPCAO 6 - CONSULTAR INVESTIDORES


    private static void consultarInvestidores() {
        System.out.println("\n Investidores Cadastrados ");

        if (shakHub.getTotalInvestidores() == 0) {
            System.out.println("Nenhum investidor cadastrado.");
            return;
        }

        Investidor[] investidores = shakHub.getInvestidores();
        for (int i = 0; i < shakHub.getTotalInvestidores(); i++) {
            System.out.println(investidores[i]);
        }

        System.out.println("\nDeseja consultar as startups de um investidor especifico? (1-Sim / 0-Nao)");
        int opcao = lerInteiro("Opcao: ");
        if (opcao == 1) {
            consultarStartupsPorInvestidor();
        }
    }

    private static void consultarStartupsPorInvestidor() {
        int idInvestidor = lerInteiro("ID do investidor: ");
        Investidor investidor = shakHub.buscarInvestidorPorId(idInvestidor);
        if (investidor == null) {
            System.out.println("Erro: investidor nao encontrado.");
            return;
        }

        int total = shakHub.contarStartupsPorInvestidor(idInvestidor);
        System.out.println("\nStartups associadas a " + investidor.getNome() + ":");
        if (total == 0) {
            System.out.println("  Nenhuma startup associada a este investidor");
            return;
        }

        Startup[] resultado = shakHub.consultarStartupsPorInvestidor(idInvestidor);
        for (int i = 0; i < total; i++) {
            System.out.println("  " + resultado[i]);
        }
    }

    // OPCAO 7 - CONSULTAR INVESTIMENTOS

    private static void consultarInvestimentos() {
        System.out.println("\n Investimentos Realizados");

        if (shakHub.getTotalInvestimentos() == 0) {
            System.out.println("Nenhum investimento cadastrado");
            return;
        }

        Investimento[] investimentos = shakHub.getInvestimentos();
        double totalGeral = 0;
        for (int i = 0; i < shakHub.getTotalInvestimentos(); i++) {
            System.out.println(investimentos[i]);
            totalGeral += investimentos[i].getValor();
        }

        System.out.println("\nValor total investido no sistema: R$ " + String.format("%.2f", totalGeral));
    }

    // OPCAO 8 - CALCULAR VALUATION

    private static void calcularValuation() {
        System.out.println("\n Calcular Valuation ");

        if (shakHub.getTotalStartups() == 0) {
            System.out.println("Nenhuma startup cadastrada.");
            return;
        }

        listarStartupsResumido();
        int idStartup = lerInteiro("ID da startup: ");

        Valuation valuation = shakHub.calcularValuation(idStartup);
        if (valuation == null) {
            System.out.println("Erro: startup nao encontrada");
            return;
        }

        System.out.println("\nValuation da startup '" + valuation.getStartup().getNome() + "':");
        System.out.println("Valor total captado: R$ " + String.format("%.2f", valuation.getValorCaptado()));
    }

    // OPCAO 9 - RANKING DE STARTUPS

    private static void exibirRankingStartups() {
        System.out.println("\n Ranking de Startups (por IPU) ");

        if (shakHub.getTotalStartups() == 0) {
            System.out.println("Nenhuma startup cadastrada");
            return;
        }

        int[] ranking = shakHub.obterRankingStartups();
        Startup[] startups = shakHub.getStartups();

        for (int i = 0; i < ranking.length; i++) {
            Startup startup = startups[ranking[i]];
            double ipu = shakHub.calcularIPU(startup);
            String classificacao = shakHub.classificarIPU(ipu);
            System.out.println((i + 1) + "o lugar - " + startup.getNome() +
                    " | IPU: " + String.format("%.2f", ipu) +
                    " | Classificacao: " + classificacao);
        }
    }

    // OPCAO 10 - INDICE DE UNICORNIZACAO

    private static void exibirIndiceUnicornizacao() {
        System.out.println("\n Indice de Potencial de Unicornizacao (IPU) ");

        if (shakHub.getTotalStartups() == 0) {
            System.out.println("Nenhuma startup cadastrada.");
            return;
        }

        Startup[] startups = shakHub.getStartups();

        // Startup mais promissora
        int indiceMaisPromissora = shakHub.indiceStartupMaisPromissora();
        Startup maisPromissora = startups[indiceMaisPromissora];
        System.out.println("Startup mais promissora: " + maisPromissora.getNome() +
                " (IPU: " + String.format("%.2f", shakHub.calcularIPU(maisPromissora)) + ")");

        // Startup com maior volume de investimentos
        int indiceMaiorVolume = shakHub.indiceStartupMaiorVolumeInvestimento();
        Startup maiorVolume = startups[indiceMaiorVolume];
        System.out.println("Startup com maior volume de investimentos: " + maiorVolume.getNome());

        // Investidor com maior valor investido
        if (shakHub.getTotalInvestidores() > 0) {
            int indiceMaiorInvestidor = shakHub.indiceInvestidorMaiorValorInvestido();
            Investidor[] investidores = shakHub.getInvestidores();
            Investidor maiorInvestidor = investidores[indiceMaiorInvestidor];
            System.out.println("Investidor com maior valor investido: " + maiorInvestidor.getNome());
        }

        // Ranking completo
        System.out.println("\nRanking completo das startups:");
        int[] ranking = shakHub.obterRankingStartups();
        for (int i = 0; i < ranking.length; i++) {
            Startup startup = startups[ranking[i]];
            double ipu = shakHub.calcularIPU(startup);
            System.out.println("  " + (i + 1) + "o - " + startup.getNome() + " | IPU: " + String.format("%.2f", ipu));
        }

        // Classificacao automatica de cada startup
        System.out.println("\nClassificacao automatica de cada startup:");
        for (int i = 0; i < shakHub.getTotalStartups(); i++) {
            Startup startup = startups[i];
            double ipu = shakHub.calcularIPU(startup);
            String classificacao = shakHub.classificarIPU(ipu);
            System.out.println("  " + startup.getNome() + " -> " + classificacao + " (IPU: " + String.format("%.2f", ipu) + ")");
        }
    }

    // METODOS AUXILIARES

    private static void listarInvestidoresResumido() {
        System.out.println("Investidores disponiveis:");
        Investidor[] investidores = shakHub.getInvestidores();
        for (int i = 0; i < shakHub.getTotalInvestidores(); i++) {
            System.out.println("  ID " + investidores[i].getId() + " - " + investidores[i].getNome());
        }
    }

    private static void listarStartupsResumido() {
        System.out.println("Startups disponiveis:");
        Startup[] startups = shakHub.getStartups();
        for (int i = 0; i < shakHub.getTotalStartups(); i++) {
            System.out.println("  ID " + startups[i].getId() + " - " + startups[i].getNome());
        }
    }

    private static int lerInteiro(String mensagem) {
        int valor;
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine();
            try {
                valor = Integer.parseInt(entrada.trim());
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida. Digite um numero inteiro");
            }
        }
    }

    private static double lerDouble(String mensagem) {
        double valor;
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine();
            try {
                valor = Double.parseDouble(entrada.trim().replace(",", "."));
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida. Digite um numero (use ponto ou virgula para decimais)");
            }
        }
    }

    private static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine();
    }
}
