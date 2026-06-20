
public class ShakHub {

    private static final int CAPACIDADE_MAXIMA = 50;

    private Investidor[] investidores;
    private int totalInvestidores;

    private Startup[] startups;
    private int totalStartups;

    private Investimento[] investimentos;
    private int totalInvestimentos;

    private int proximoIdInvestidor;
    private int proximoIdStartup;
    private int proximoIdPitch;
    private int proximoIdInvestimento;

    public ShakHub() {
        investidores = new Investidor[CAPACIDADE_MAXIMA];
        totalInvestidores = 0;

        startups = new Startup[CAPACIDADE_MAXIMA];
        totalStartups = 0;

        investimentos = new Investimento[CAPACIDADE_MAXIMA];
        totalInvestimentos = 0;

        proximoIdInvestidor = 1;
        proximoIdStartup = 1;
        proximoIdPitch = 1;
        proximoIdInvestimento = 1;
    }

    // CADASTRO DE INVESTIDOR


    public String cadastrarInvestidor(String nome, String email) {
        if (nome == null || nome.trim().isEmpty()) {
            return "Erro: nome do investidor nao pode ser vazio.";
        }
        if (email == null || email.trim().isEmpty() || !email.contains("@")) {
            return "Erro: e-mail invalido.";
        }
        if (totalInvestidores >= investidores.length) {
            return "Erro: capacidade maxima de investidores atingida.";
        }
        if (buscarInvestidorPorEmail(email) != null) {
            return "Erro: ja existe um investidor cadastrado com este e-mail.";
        }

        Investidor novo = new Investidor(proximoIdInvestidor, nome, email);
        investidores[totalInvestidores] = novo;
        totalInvestidores++;
        proximoIdInvestidor++;

        return "Investidor cadastrado com sucesso! ID: " + novo.getId();
    }

    public Investidor buscarInvestidorPorEmail(String email) {
        for (int i = 0; i < totalInvestidores; i++) {
            if (investidores[i].getEmail().equalsIgnoreCase(email)) {
                return investidores[i];
            }
        }
        return null;
    }

    public Investidor buscarInvestidorPorId(int id) {
        for (int i = 0; i < totalInvestidores; i++) {
            if (investidores[i].getId() == id) {
                return investidores[i];
            }
        }
        return null;
    }

    // CADASTRO DE STARTUP


    public String cadastrarStartup(String nome, String segmento, String dataFundacao, int idInvestidor) {
        if (nome == null || nome.trim().isEmpty()) {
            return "Erro: nome da startup nao pode ser vazio.";
        }
        if (segmento == null || segmento.trim().isEmpty()) {
            return "Erro: segmento nao pode ser vazio.";
        }
        if (!Startup.dataValida(dataFundacao)) {
            return "Erro: data de fundacao invalida. Use o formato dd/MM/yyyy.";
        }
        if (totalStartups >= startups.length) {
            return "Erro: capacidade maxima de startups atingida.";
        }

        Investidor investidor = buscarInvestidorPorId(idInvestidor);
        if (investidor == null) {
            return "Erro: investidor com ID " + idInvestidor + " nao encontrado.";
        }

        Startup nova = new Startup(proximoIdStartup, nome, segmento, dataFundacao, investidor, CAPACIDADE_MAXIMA);
        startups[totalStartups] = nova;
        totalStartups++;
        proximoIdStartup++;

        return "Startup cadastrada com sucesso! ID: " + nova.getId();
    }

    public Startup buscarStartupPorId(int id) {
        for (int i = 0; i < totalStartups; i++) {
            if (startups[i].getId() == id) {
                return startups[i];
            }
        }
        return null;
    }


    // ADICIONAR PITCH

    public String adicionarPitch(int idStartup, String titulo, double notaInovacao, double notaMercado) {
        if (titulo == null || titulo.trim().isEmpty()) {
            return "Erro: titulo do pitch nao pode ser vazio.";
        }
        if (notaInovacao < 0 || notaInovacao > 10 || notaMercado < 0 || notaMercado > 10) {
            return "Erro: as notas devem estar entre 0 e 10.";
        }

        Startup startup = buscarStartupPorId(idStartup);
        if (startup == null) {
            return "Erro: startup com ID " + idStartup + " nao encontrada.";
        }

        Pitch novo = new Pitch(proximoIdPitch, titulo, notaInovacao, notaMercado, startup);
        boolean sucesso = startup.adicionarPitch(novo);
        if (!sucesso) {
            return "Erro: capacidade maxima de pitches para esta startup atingida.";
        }
        proximoIdPitch++;

        return "Pitch adicionado com sucesso! ID: " + novo.getId();
    }

    // ADICIONAR INVESTIMENTO

    public String adicionarInvestimento(int idStartup, int idInvestidor, double valor, double percentualParticipacao) {
        if (valor <= 0) {
            return "Erro: valor do investimento deve ser maior que zero.";
        }
        if (percentualParticipacao < 0 || percentualParticipacao > 100) {
            return "Erro: percentual de participacao deve estar entre 0 e 100.";
        }
        if (totalInvestimentos >= investimentos.length) {
            return "Erro: capacidade maxima de investimentos atingida.";
        }

        Startup startup = buscarStartupPorId(idStartup);
        if (startup == null) {
            return "Erro: startup com ID " + idStartup + " nao encontrada.";
        }

        Investidor investidor = buscarInvestidorPorId(idInvestidor);
        if (investidor == null) {
            return "Erro: investidor com ID " + idInvestidor + " nao encontrado.";
        }

        Investimento novo = new Investimento(proximoIdInvestimento, valor, percentualParticipacao, startup, investidor);

        boolean sucessoStartup = startup.adicionarInvestimento(novo);
        if (!sucessoStartup) {
            return "Erro: capacidade maxima de investimentos para esta startup atingida.";
        }

        investimentos[totalInvestimentos] = novo;
        totalInvestimentos++;
        proximoIdInvestimento++;

        return "Investimento de R$ " + String.format("%.2f", valor) + " registrado com sucesso! ID: " + novo.getId();
    }

    // CONSULTAS

    public Investidor[] getInvestidores() {
        return investidores;
    }

    public int getTotalInvestidores() {
        return totalInvestidores;
    }

    public Startup[] getStartups() {
        return startups;
    }

    public int getTotalStartups() {
        return totalStartups;
    }

    public Investimento[] getInvestimentos() {
        return investimentos;
    }

    public int getTotalInvestimentos() {
        return totalInvestimentos;
    }






    public Startup[] consultarStartupsPorInvestidor(int idInvestidor) {
        Startup[] resultado = new Startup[totalStartups];
        int count = 0;
        for (int i = 0; i < totalStartups; i++) {
            if (startups[i].getInvestidor() != null && startups[i].getInvestidor().getId() == idInvestidor) {
                resultado[count] = startups[i];
                count++;
            }
        }
        return resultado;
    }

    public int contarStartupsPorInvestidor(int idInvestidor) {
        int count = 0;
        for (int i = 0; i < totalStartups; i++) {
            if (startups[i].getInvestidor() != null && startups[i].getInvestidor().getId() == idInvestidor) {
                count++;
            }
        }
        return count;
    }

    // VALUATION

    public Valuation calcularValuation(int idStartup) {
        Startup startup = buscarStartupPorId(idStartup);
        if (startup == null) {
            return null;
        }
        Valuation valuation = new Valuation(startup);
        valuation.calcularTotalCaptado();
        return valuation;
    }

    // INDICE DE POTENCIAL DE UNICORNIZACAO (IPU)


    public double calcularIPU(Startup startup) {
        Pitch[] pitches = startup.getPitches();
        int totalPitches = startup.getTotalPitches();

        double somaMedias = 0;
        for (int i = 0; i < totalPitches; i++) {
            somaMedias += pitches[i].calcularNotaMedia();
        }
        double mediaPitches = (totalPitches > 0) ? (somaMedias / totalPitches) : 0;

        double valorCaptado = 0;
        Investimento[] investimentosDaStartup = startup.getInvestimentos();
        int totalInvestimentosDaStartup = startup.getTotalInvestimentos();
        for (int i = 0; i < totalInvestimentosDaStartup; i++) {
            valorCaptado += investimentosDaStartup[i].getValor();
        }

        return (mediaPitches * 10) + (valorCaptado / 1000.0);
    }


    public String classificarIPU(double pontuacao) {
        if (pontuacao <= 100) {
            return "Startup Inicial";
        } else if (pontuacao <= 250) {
            return "Startup Promissora";
        } else if (pontuacao <= 500) {
            return "Startup em Crescimento";
        } else {
            return "Potencial Unicornio";
        }
    }



    public int indiceStartupMaisPromissora() {
        if (totalStartups == 0) {
            return -1;
        }
        int indiceMaior = 0;
        double maiorIPU = calcularIPU(startups[0]);
        for (int i = 1; i < totalStartups; i++) {
            double ipuAtual = calcularIPU(startups[i]);
            if (ipuAtual > maiorIPU) {
                maiorIPU = ipuAtual;
                indiceMaior = i;
            }
        }
        return indiceMaior;
    }




    public int indiceStartupMaiorVolumeInvestimento() {
        if (totalStartups == 0) {
            return -1;
        }
        int indiceMaior = 0;
        double maiorVolume = somarInvestimentosDaStartup(startups[0]);
        for (int i = 1; i < totalStartups; i++) {
            double volumeAtual = somarInvestimentosDaStartup(startups[i]);
            if (volumeAtual > maiorVolume) {
                maiorVolume = volumeAtual;
                indiceMaior = i;
            }
        }
        return indiceMaior;
    }

    private double somarInvestimentosDaStartup(Startup startup) {
        double total = 0;
        Investimento[] investimentosDaStartup = startup.getInvestimentos();
        int totalInvestimentosDaStartup = startup.getTotalInvestimentos();
        for (int i = 0; i < totalInvestimentosDaStartup; i++) {
            total += investimentosDaStartup[i].getValor();
        }
        return total;
    }



    public int indiceInvestidorMaiorValorInvestido() {
        if (totalInvestidores == 0) {
            return -1;
        }
        int indiceMaior = 0;
        double maiorValor = somarInvestimentosDoInvestidor(investidores[0].getId());
        for (int i = 1; i < totalInvestidores; i++) {
            double valorAtual = somarInvestimentosDoInvestidor(investidores[i].getId());
            if (valorAtual > maiorValor) {
                maiorValor = valorAtual;
                indiceMaior = i;
            }
        }
        return indiceMaior;
    }

    public double somarInvestimentosDoInvestidor(int idInvestidor) {
        double total = 0;
        for (int i = 0; i < totalInvestimentos; i++) {
            if (investimentos[i].getInvestidor() != null && investimentos[i].getInvestidor().getId() == idInvestidor) {
                total += investimentos[i].getValor();
            }
        }
        return total;
    }



    public int[] obterRankingStartups() {
        int[] indices = new int[totalStartups];
        double[] pontuacoes = new double[totalStartups];

        for (int i = 0; i < totalStartups; i++) {
            indices[i] = i;
            pontuacoes[i] = calcularIPU(startups[i]);
        }

        // Ordenacao simples  por pontuacao decrescente
        for (int i = 0; i < totalStartups - 1; i++) {
            for (int j = 0; j < totalStartups - 1 - i; j++) {
                if (pontuacoes[j] < pontuacoes[j + 1]) {
                    double tempPontuacao = pontuacoes[j];
                    pontuacoes[j] = pontuacoes[j + 1];
                    pontuacoes[j + 1] = tempPontuacao;

                    int tempIndice = indices[j];
                    indices[j] = indices[j + 1];
                    indices[j + 1] = tempIndice;
                }
            }
        }

        return indices;
    }
}
