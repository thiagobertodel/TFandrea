import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;


public class Startup {

    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private int id;
    private String nome;
    private String segmento;
    private String dataFundacao;
    private Investidor investidor;

    // Vetor de pitches associados a esta startup (armazenados em ordem de cadastro).
    private Pitch[] pitches;
    private int totalPitches;

    // Vetor de investimentos associados a esta startup.
    private Investimento[] investimentos;
    private int totalInvestimentos;

    public Startup(int id, String nome, String segmento, String dataFundacao, Investidor investidor, int capacidadeMaxima) {
        this.id = id;
        this.nome = nome;
        this.segmento = segmento;
        this.dataFundacao = dataFundacao;
        this.investidor = investidor;
        this.pitches = new Pitch[capacidadeMaxima];
        this.totalPitches = 0;
        this.investimentos = new Investimento[capacidadeMaxima];
        this.totalInvestimentos = 0;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSegmento() {
        return segmento;
    }

    public void setSegmento(String segmento) {
        this.segmento = segmento;
    }

    public String getDataFundacao() {
        return dataFundacao;
    }

    public void setDataFundacao(String dataFundacao) {
        this.dataFundacao = dataFundacao;
    }

    public Investidor getInvestidor() {
        return investidor;
    }

    public void setInvestidor(Investidor investidor) {
        this.investidor = investidor;
    }

    public Pitch[] getPitches() {
        return pitches;
    }

    public int getTotalPitches() {
        return totalPitches;
    }

    public Investimento[] getInvestimentos() {
        return investimentos;
    }

    public int getTotalInvestimentos() {
        return totalInvestimentos;
    }

    /**
     * Valida se uma data esta no formato dd/MM/yyyy e e uma data valida do calendario.
     */
    public static boolean dataValida(String data) {
        try {
            LocalDate.parse(data, FORMATO_DATA);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }


    public boolean adicionarPitch(Pitch pitch) {
        if (totalPitches >= pitches.length) {
            return false;
        }
        pitches[totalPitches] = pitch;
        totalPitches++;
        return true;
    }


    public boolean adicionarInvestimento(Investimento investimento) {
        if (totalInvestimentos >= investimentos.length) {
            return false;
        }
        investimentos[totalInvestimentos] = investimento;
        totalInvestimentos++;
        return true;
    }


    public String calcularTempoExistencia() {
        try {
            LocalDate fundacao = LocalDate.parse(dataFundacao, FORMATO_DATA);
            LocalDate hoje = LocalDate.now();

            if (fundacao.isAfter(hoje)) {
                return "Data de fundacao invalida (futuro)";
            }

            Period periodo = Period.between(fundacao, hoje);
            return periodo.getYears() + " ano(s) e " + periodo.getMonths() + " mes(es)";
        } catch (DateTimeParseException e) {
            return "Data de fundacao invalida";
        }
    }

    @Override
    public String toString() {
        return "Startup{id=" + id + ", nome='" + nome + "', segmento='" + segmento +
                "', dataFundacao='" + dataFundacao + "', investidor=" +
                (investidor != null ? investidor.getNome() : "nenhum") + "}";
    }
}
