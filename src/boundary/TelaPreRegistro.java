package boundary;

import controle.ControlePreRegistro;
import excecoes.DadoInvalidoException;
import pessoas.Cidadao;
import registros.PreRegistro;

public class TelaPreRegistro {
    private ControlePreRegistro controle;

    public TelaPreRegistro(ControlePreRegistro controle) {
        this.controle = controle;
    }

    public PreRegistro solicitarRegistro(Cidadao cidadao, String descricao) throws DadoInvalidoException {
        return controle.solicitarRegistro(descricao, cidadao);
    }
}
