package boundary;

import controle.ControleDiligencia;
import excecoes.DadoInvalidoException;
import registros.InqueritoPolicial;
import registros.LaudoPericial;
import registros.Oitiva;
import registros.Prova;
import java.util.Date;

public class TelaDiligencia {
    private ControleDiligencia controle;

    public TelaDiligencia(ControleDiligencia controle) {
        this.controle = controle;
    }

    public Oitiva registrarDiligencia(InqueritoPolicial inquerito, Date dataHora, boolean gravada, String transcricao)
            throws DadoInvalidoException {
        return controle.registrarDiligencia(inquerito, dataHora, gravada, transcricao);
    }

    public Prova anexarProva(InqueritoPolicial inquerito, String descricao) throws DadoInvalidoException {
        return controle.anexarProva(inquerito, descricao);
    }

    public LaudoPericial anexarLaudo(InqueritoPolicial inquerito, String tipoPericia) throws DadoInvalidoException {
        return controle.anexarLaudo(inquerito, tipoPericia);
    }
}
