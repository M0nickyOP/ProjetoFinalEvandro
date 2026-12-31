package boundary;

import controle.ControleBoletim;
import excecoes.DadoInvalidoException;
import pessoas.Escrivao;
import registros.BoletimOcorrencia;
import registros.PreRegistro;

public class TelaValidacao {
    private ControleBoletim controle;

    public TelaValidacao(ControleBoletim controle) {
        this.controle = controle;
    }

    public void validar(PreRegistro preRegistro) throws DadoInvalidoException {
        controle.validarPreRegistro(preRegistro);
    }

    public void solicitarCorrecao(PreRegistro preRegistro) throws DadoInvalidoException {
        controle.solicitarCorrecao(preRegistro);
    }

    public BoletimOcorrencia gerarBoletim(PreRegistro preRegistro, Escrivao escrivao, int protocolo, String tipoOcorrencia)
            throws DadoInvalidoException {
        return controle.gerarBoletim(preRegistro, escrivao, protocolo, tipoOcorrencia);
    }
}
