package registros;

import java.util.Date;

public class Oitiva {
    private Date data_hora;
    private boolean gravada;
    private String transcricao;

    public Oitiva(Date data_hora, boolean gravada, String transcricao) {
        this.data_hora = data_hora;
        this.gravada = gravada;
        this.transcricao = transcricao;
    }

    public Date getData_hora() {
        return data_hora;
    }

    public boolean isGravada() {
        return gravada;
    }

    public String getTranscricao() {
        return transcricao;
    }

    public void setTranscricao(String transcricao) {
        this.transcricao = transcricao;
    }
}
