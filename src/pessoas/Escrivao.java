package pessoas;

import excecoes.DadoInvalidoException;
import registros.BoletimOcorrencia;

public class Escrivao extends Usuario{

    public Escrivao(String nome, String login, String senha) {
        super(nome, login, senha);
    }

    @Override
    public Boolean logar(String login, String senha) throws DadoInvalidoException {
        return super.logar(login, senha);
    }
}