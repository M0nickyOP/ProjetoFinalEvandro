package controle;

import excecoes.DadoInvalidoException;
import registros.InqueritoPolicial;
import registros.LaudoPericial;
import registros.Oitiva;
import registros.Prova;
import java.util.Date;

public class ControleDiligencia {
    public Oitiva registrarDiligencia(InqueritoPolicial inquerito, Date dataHora, boolean gravada, String transcricao)
            throws DadoInvalidoException {
        if (inquerito == null) {
            throw new DadoInvalidoException("Inquerito obrigatorio");
        }
        if (dataHora == null) {
            throw new DadoInvalidoException("Data/hora obrigatoria");
        }
        Oitiva oitiva = new Oitiva(dataHora, gravada, transcricao);
        inquerito.adicionarOitiva(oitiva);
        return oitiva;
    }

    public Prova anexarProva(InqueritoPolicial inquerito, String descricao) throws DadoInvalidoException {
        if (inquerito == null) {
            throw new DadoInvalidoException("Inquerito obrigatorio");
        }
        if (descricao == null || descricao.trim().isEmpty()) {
            throw new DadoInvalidoException("Descricao obrigatoria");
        }
        Prova prova = new Prova(descricao);
        inquerito.adicionarProva(prova);
        return prova;
    }

    public LaudoPericial anexarLaudo(InqueritoPolicial inquerito, String tipoPericia) throws DadoInvalidoException {
        if (inquerito == null) {
            throw new DadoInvalidoException("Inquerito obrigatorio");
        }
        if (tipoPericia == null || tipoPericia.trim().isEmpty()) {
            throw new DadoInvalidoException("Tipo de pericia obrigatorio");
        }
        LaudoPericial laudo = new LaudoPericial(tipoPericia);
        inquerito.adicionarLaudo(laudo);
        return laudo;
    }
}
