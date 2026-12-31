package registros;

import pessoas.Delegado;
import pessoas.Investigador;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class InqueritoPolicial {
    private int id;
    private Date data_abertura;
    private BoletimOcorrencia boletim;
    private Delegado delegado;
    private List<Investigador> investigadores = new ArrayList<>();
    private List<Oitiva> oitivas = new ArrayList<>();
    private List<Prova> provas = new ArrayList<>();
    private List<LaudoPericial> laudos = new ArrayList<>();
    private RelatorioFinal relatorio;

    public InqueritoPolicial(int id, Date data_abertura, BoletimOcorrencia boletim, Delegado delegado) {
        this.id = id;
        this.data_abertura = data_abertura;
        this.boletim = boletim;
        this.delegado = delegado;
    }

    public int getId() {
        return id;
    }

    public Date getData_abertura() {
        return data_abertura;
    }

    public BoletimOcorrencia getBoletim() {
        return boletim;
    }

    public Delegado getDelegado() {
        return delegado;
    }

    public List<Investigador> getInvestigadores() {
        return investigadores;
    }

    public List<Oitiva> getOitivas() {
        return oitivas;
    }

    public List<Prova> getProvas() {
        return provas;
    }

    public List<LaudoPericial> getLaudos() {
        return laudos;
    }

    public RelatorioFinal getRelatorio() {
        return relatorio;
    }

    public void adicionarInvestigador(Investigador investigador) {
        if (investigador != null && !investigadores.contains(investigador)) {
            investigadores.add(investigador);
            investigador.adicionarInquerito(this);
        }
    }

    public void adicionarOitiva(Oitiva oitiva) {
        if (oitiva != null && !oitivas.contains(oitiva)) {
            oitivas.add(oitiva);
        }
    }

    public void adicionarProva(Prova prova) {
        if (prova != null && !provas.contains(prova)) {
            provas.add(prova);
        }
    }

    public void adicionarLaudo(LaudoPericial laudo) {
        if (laudo != null && !laudos.contains(laudo)) {
            laudos.add(laudo);
        }
    }

    public void setRelatorio(RelatorioFinal relatorio) {
        this.relatorio = relatorio;
    }
}
