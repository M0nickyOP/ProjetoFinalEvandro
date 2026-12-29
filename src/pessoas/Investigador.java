import excecoes.DadoInvalidoException;

public class Investigador extends Usuario {
    @Override
    public Boolean logar(String login, String senha) throws DadoInvalidoException {
        return super.logar(login, senha);
    }
    
}
