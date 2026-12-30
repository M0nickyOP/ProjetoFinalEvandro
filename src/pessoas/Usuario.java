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

        public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
    
}