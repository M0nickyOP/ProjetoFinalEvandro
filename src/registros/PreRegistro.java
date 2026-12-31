package registros;

import pessoas.Cidadao;
import java.util.Date;

public class PreRegistro {
    private Date data_hora;
    private String descricao;
    private StatusDenuncia status;
    private Cidadao cidadao;
    private BoletimOcorrencia boletim;

    public PreRegistro(String descricao, Cidadao cidadao) {
        this.data_hora = new Date();
        this.descricao = descricao;
        this.status = StatusDenuncia.Pendente;
        this.cidadao = cidadao;
        if (cidadao != null) {
            cidadao.adicionarRegistro(this);
        }
    }

    public Date getData_hora() {
        return data_hora;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public StatusDenuncia getStatus() {
        return status;
    }

    public void setStatus(StatusDenuncia status) {
        this.status = status;
    }

    public Cidadao getCidadao() {
        return cidadao;
    }

    public BoletimOcorrencia getBoletim() {
        return boletim;
    }

    public void setBoletim(BoletimOcorrencia boletim) {
        this.boletim = boletim;
    }
}
