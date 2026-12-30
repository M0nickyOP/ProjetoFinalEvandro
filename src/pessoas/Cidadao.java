package pessoas;
import excecoes.DadoInvalidoException;
import registros.PreRegistro;
import java.util.ArrayList;
import java.util.List;

public class Cidadao extends Usuario {
    private String cpf;
    private String profissao;
    private List<PreRegistro> registros = new ArrayList<>();

    public Cidadao(String nome, String login, String senha, String cpf, String profissao) {
        super(nome, login, senha);
        this.cpf = cpf;
        this.profissao = profissao;
    }

    @Override
    public Boolean logar(String login, String senha) throws DadoInvalidoException {
        return super.logar(login, senha);
    }

    public void adicionarRegistro(PreRegistro preRegistro) {
        if (preRegistro != null && !registros.contains(preRegistro)) {
            registros.add(preRegistro);
        }
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getProfissao() {
        return profissao;
    }

    public void setProfissao(String profissao) {
        this.profissao = profissao;
    }

    public List<PreRegistro> getRegistros() {
        return registros;
    }
}
