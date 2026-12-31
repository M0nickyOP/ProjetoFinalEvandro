package boundary;

import controle.ControleInquerito;
import excecoes.DadoInvalidoException;
import pessoas.Delegado;
import registros.BoletimOcorrencia;
import registros.InqueritoPolicial;
import registros.RelatorioFinal;

public class TelaInquerito {
    private ControleInquerito controle;

    public TelaInquerito(ControleInquerito controle) {
        this.controle = controle;
    }

    public InqueritoPolicial instaurar(BoletimOcorrencia boletim, Delegado delegado, int id)
            throws DadoInvalidoException {
        return controle.instaurarInquerito(boletim, delegado, id);
    }

    public RelatorioFinal emitirRelatorio(InqueritoPolicial inquerito) throws DadoInvalidoException {
        return controle.emitirRelatorio(inquerito);
    }
}
