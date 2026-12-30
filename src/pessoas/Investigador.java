package pessoas;
import excecoes.DadoInvalidoException;

public class Investigador extends Usuario {
    public Investigador(String nome, String login, String senha) {
        super(nome, login, senha);
    }
    @Override
    public Boolean logar(String login, String senha) throws DadoInvalidoException {
        return super.logar(login, senha);
    }
    
}
