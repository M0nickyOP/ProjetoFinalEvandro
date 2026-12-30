package pessoas;

import java.util.ArrayList;
import excecoes.DadoInvalidoException;
import registros.BoletimOcorrencia;
import java.util.List;

public class Escrivao extends Usuario{
    private List<BoletimOcorrencia> boletins = new ArrayList<>();

    public Escrivao(String nome, String login, String senha) {
        super(nome, login, senha);
    }

    @Override
    public Boolean logar(String login, String senha) throws DadoInvalidoException {
        return super.logar(login, senha);
    }

    public void adicionarBoletim(BoletimOcorrencia boletim) {
        if (boletim != null && !boletins.contains(boletim)) {
            boletins.add(boletim);
        }
    }

    public List<BoletimOcorrencia> getBoletins() {
        return boletins;
    }
}