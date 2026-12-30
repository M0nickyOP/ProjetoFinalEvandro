package registros;
import pessoas.Escrivao;

public class BoletimOcorrencia {
    private int protocolo;
    private String tipo_ocorrencia;
    private Escrivao escrivao;
    private PreRegistro preRegistro;
    private InqueritoPolicial inquerito;

    public BoletimOcorrencia(int protocolo, String tipo_ocorrencia, Escrivao escrivao, PreRegistro preRegistro) {
        this.protocolo = protocolo;
        this.tipo_ocorrencia = tipo_ocorrencia;
        this.escrivao = escrivao;
        this.preRegistro = preRegistro;
    }

    public int getProtocolo() {
        return protocolo;
    }

    public String getTipo_ocorrencia() {
        return tipo_ocorrencia;
    }

    public Escrivao getEscrivao() {
        return escrivao;
    }

    public PreRegistro getPreRegistro() {
        return preRegistro;
    }

    public InqueritoPolicial getInquerito() {
        return inquerito;
    }

    public void setInquerito(InqueritoPolicial inquerito) {
        this.inquerito = inquerito;
    }
}
