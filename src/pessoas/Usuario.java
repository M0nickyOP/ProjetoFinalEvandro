import excecoes.DadoInvalidoException;

public abstract class Usuario {
    private String nome;
    private String login;
    private String senha;

    public Boolean logar(String login, String senha) throws DadoInvalidoException{
        if (login != this.login){
            throw new DadoInvalidoException("Login invalido");
        }
        //antes da senhorita Monicky surtar, não tem banco de dados, quer que login seja o que porra?
        if (this.senha != senha){
            throw new DadoInvalidoException("Senha invalida");
        }
        return true;
    }
    
}