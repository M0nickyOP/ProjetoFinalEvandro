package controle;

import excecoes.DadoInvalidoException;
import pessoas.Escrivao;
import registros.BoletimOcorrencia;
import registros.PreRegistro;
import registros.StatusDenuncia;
import java.util.ArrayList;
import java.util.List;

public class ControleBoletim {
    private List<BoletimOcorrencia> boletins = new ArrayList<>();

    public void validarPreRegistro(PreRegistro preRegistro) throws DadoInvalidoException {
        if (preRegistro == null) {
            throw new DadoInvalidoException("Pre-registro obrigatorio");
        }
        if (preRegistro.getStatus() == StatusDenuncia.Validado) {
            throw new DadoInvalidoException("Pre-registro ja validado");
        }
        preRegistro.setStatus(StatusDenuncia.Validado);
    }

    public void solicitarCorrecao(PreRegistro preRegistro) throws DadoInvalidoException {
        if (preRegistro == null) {
            throw new DadoInvalidoException("Pre-registro obrigatorio");
        }
        if (preRegistro.getStatus() == StatusDenuncia.Validado) {
            throw new DadoInvalidoException("Pre-registro ja validado; nao pode solicitar correcao");
        }
        preRegistro.setStatus(StatusDenuncia.EmCorrecao);
    }

    public BoletimOcorrencia gerarBoletim(PreRegistro preRegistro, Escrivao escrivao, int protocolo, String tipoOcorrencia)
            throws DadoInvalidoException {
        if (preRegistro == null) {
            throw new DadoInvalidoException("Pre-registro obrigatorio");
        }
        if (escrivao == null) {
            throw new DadoInvalidoException("Escrivao obrigatorio");
        }
        if (preRegistro.getStatus() != StatusDenuncia.Validado) {
            throw new DadoInvalidoException("Pre-registro precisa estar validado para gerar boletim");
        }
        if (preRegistro.getBoletim() != null) {
            throw new DadoInvalidoException("Boletim ja gerado para este pre-registro");
        }
        if (tipoOcorrencia == null || tipoOcorrencia.trim().isEmpty()) {
            throw new DadoInvalidoException("Tipo de ocorrencia obrigatorio");
        }
        BoletimOcorrencia boletim = new BoletimOcorrencia(protocolo, tipoOcorrencia, escrivao, preRegistro);
        preRegistro.setBoletim(boletim);
        escrivao.adicionarBoletim(boletim);
        boletins.add(boletim);
        return boletim;
    }

    public List<BoletimOcorrencia> getBoletins() {
        return boletins;
    }
}
