package pessoas;
import java.util.Objects;

import excecoes.DadoInvalidoException;

public abstract class Usuario {
    private String nome;
    private String login;
    private String senha;

    public Usuario(String nome, String login, String senha) {
        this.nome = nome;
        this.login = login;
        this.senha = senha;
    }

    public Boolean logar(String login, String senha) throws DadoInvalidoException {
        if (!Objects.equals(login, this.login)) {
            throw new DadoInvalidoException("Login invalido");
        }
        if (!Objects.equals(senha, this.senha)) {
            throw new DadoInvalidoException("Senha invalida");
        }
        return true;
    }
    
}