package controle;

import excecoes.DadoInvalidoException;
import pessoas.Cidadao;
import registros.PreRegistro;
import registros.StatusDenuncia;
import java.util.ArrayList;
import java.util.List;

public class ControlePreRegistro {
    private List<PreRegistro> preRegistros = new ArrayList<>();

    public PreRegistro solicitarRegistro(String descricao, Cidadao cidadao) throws DadoInvalidoException {
        if (cidadao == null) {
            throw new DadoInvalidoException("Cidadao obrigatorio");
        }
        if (descricao == null || descricao.trim().isEmpty()) {
            throw new DadoInvalidoException("Descricao obrigatoria");
        }
        PreRegistro preRegistro = new PreRegistro(descricao, cidadao);
        preRegistros.add(preRegistro);
        return preRegistro;
    }

    public StatusDenuncia consultarStatus(PreRegistro preRegistro) throws DadoInvalidoException {
        if (preRegistro == null) {
            throw new DadoInvalidoException("Pre-registro obrigatorio");
        }
        System.out.println("Pre-registro: " + preRegistro.getDescricao());
        System.out.println("Status: " + preRegistro.getStatus());
        return preRegistro.getStatus();
    }

    public List<PreRegistro> getPreRegistros() {
        return preRegistros;
    }
}
