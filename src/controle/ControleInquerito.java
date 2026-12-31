package controle;

import excecoes.DadoInvalidoException;
import pessoas.Delegado;
import registros.BoletimOcorrencia;
import registros.InqueritoPolicial;
import registros.RelatorioFinal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class ControleInquerito {
    private List<InqueritoPolicial> inqueritos = new ArrayList<>();

    public InqueritoPolicial instaurarInquerito(BoletimOcorrencia boletim, Delegado delegado, int id)
            throws DadoInvalidoException {
        if (boletim == null) {
            throw new DadoInvalidoException("Boletim obrigatorio");
        }
        if (delegado == null) {
            throw new DadoInvalidoException("Delegado obrigatorio");
        }
        if (boletim.getInquerito() != null) {
            throw new DadoInvalidoException("Boletim ja possui inquerito");
        }
        InqueritoPolicial inquerito = new InqueritoPolicial(id, new Date(), boletim, delegado);
        boletim.setInquerito(inquerito);
        delegado.adicionarInquerito(inquerito);
        inqueritos.add(inquerito);
        return inquerito;
    }

    public RelatorioFinal emitirRelatorio(InqueritoPolicial inquerito) throws DadoInvalidoException {
        if (inquerito == null) {
            throw new DadoInvalidoException("Inquerito obrigatorio");
        }
        if (inquerito.getRelatorio() != null) {
            throw new DadoInvalidoException("Relatorio ja emitido");
        }
        RelatorioFinal relatorio = new RelatorioFinal(new Date());
        inquerito.setRelatorio(relatorio);
        return relatorio;
    }

    public List<InqueritoPolicial> getInqueritos() {
        return inqueritos;
    }
}
