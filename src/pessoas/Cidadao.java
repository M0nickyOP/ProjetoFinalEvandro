import excecoes.DadoInvalidoException;

public class Cidadao extends Usuario{
    private String cpf;
    private String String;

    @Override
    public Boolean logar(java.lang.String login, java.lang.String senha) throws DadoInvalidoException {
        return super.logar(login, senha);
    }
}
