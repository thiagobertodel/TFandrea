
public class Investimento {

    private int id;
    private double valor;
    private double percentualParticipacao;
    private Startup startup;
    private Investidor investidor;

    public Investimento(int id, double valor, double percentualParticipacao, Startup startup, Investidor investidor) {
        this.id = id;
        this.valor = valor;
        this.percentualParticipacao = percentualParticipacao;
        this.startup = startup;
        this.investidor = investidor;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public double getPercentualParticipacao() {
        return percentualParticipacao;
    }

    public void setPercentualParticipacao(double percentualParticipacao) {
        this.percentualParticipacao = percentualParticipacao;
    }

    public Startup getStartup() {
        return startup;
    }

    public void setStartup(Startup startup) {
        this.startup = startup;
    }

    public Investidor getInvestidor() {
        return investidor;
    }

    public void setInvestidor(Investidor investidor) {
        this.investidor = investidor;
    }

    /**
     * Calcula o valor total investido na startup associada a este investimento,
     * somando todos os investimentos cadastrados para a mesma startup.
     */
    public double calcularValorTotalInvestidoNaStartup() {
        double total = 0;
        if (startup != null) {
            Investimento[] investimentosDaStartup = startup.getInvestimentos();
            int totalInvestimentos = startup.getTotalInvestimentos();
            for (int i = 0; i < totalInvestimentos; i++) {
                total += investimentosDaStartup[i].getValor();
            }
        }
        return total;
    }

    @Override
    public String toString() {
        return "Investimento{id=" + id + ", valor=" + String.format("%.2f", valor) +
                ", percentualParticipacao=" + percentualParticipacao + "%, startup='" +
                (startup != null ? startup.getNome() : "nenhuma") + "', investidor='" +
                (investidor != null ? investidor.getNome() : "nenhum") + "'}";
    }
}
