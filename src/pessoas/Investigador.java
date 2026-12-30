package pessoas;
import java.util.ArrayList;
import java.util.List;

import excecoes.DadoInvalidoException;
import registros.InqueritoPolicial;

public class Investigador extends Usuario {
    private List<InqueritoPolicial> inqueritos = new ArrayList<>();

    public Investigador(String nome, String login, String senha) {
        super(nome, login, senha);
    }

    @Override
    public Boolean logar(String login, String senha) throws DadoInvalidoException {
        return super.logar(login, senha);
    }

    public void adicionarInquerito(InqueritoPolicial inquerito) {
        if (inquerito != null && !inqueritos.contains(inquerito)) {
            inqueritos.add(inquerito);
        }
    }

    public List<InqueritoPolicial> getInqueritos() {
        return inqueritos;
    }
    
}
