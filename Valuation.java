
public class Valuation {

    private Startup startup;
    private double valorCaptado;

    public Valuation(Startup startup) {
        this.startup = startup;
        this.valorCaptado = 0;
    }

    public Startup getStartup() {
        return startup;
    }

    public void setStartup(Startup startup) {
        this.startup = startup;
    }

    public double getValorCaptado() {
        return valorCaptado;
    }

    public void setValorCaptado(double valorCaptado) {
        this.valorCaptado = valorCaptado;
    }


    public double calcularTotalCaptado() {
        double total = 0;
        if (startup != null) {
            Investimento[] investimentos = startup.getInvestimentos();
            int totalInvestimentos = startup.getTotalInvestimentos();
            for (int i = 0; i < totalInvestimentos; i++) {
                total += investimentos[i].getValor();
            }
        }
        this.valorCaptado = total;
        return total;
    }

    @Override
    public String toString() {
        return "Valuation{startup='" + (startup != null ? startup.getNome() : "nenhuma") +
                "', valorCaptado=" + String.format("%.2f", valorCaptado) + "}";
    }
}
