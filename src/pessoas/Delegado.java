package pessoas;
import excecoes.DadoInvalidoException;

public class Delegado extends Usuario{
    
    public Delegado(String nome, String login, String senha) {
        super(nome, login, senha);
    }
    @Override
    public Boolean logar(String login, String senha) throws DadoInvalidoException {
        return super.logar(login, senha);
    }
}
