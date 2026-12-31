package boundary;

import controle.ControlePreRegistro;
import excecoes.DadoInvalidoException;
import registros.PreRegistro;
import registros.StatusDenuncia;

public class TelaAcompanhar {
    private ControlePreRegistro controle;

    public TelaAcompanhar(ControlePreRegistro controle) {
        this.controle = controle;
    }

    public StatusDenuncia consultarStatus(PreRegistro preRegistro) throws DadoInvalidoException {
        return controle.consultarStatus(preRegistro);
    }
}
