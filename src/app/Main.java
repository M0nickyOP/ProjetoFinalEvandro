package app;

import boundary.TelaAcompanhar;
import boundary.TelaDiligencia;
import boundary.TelaInquerito;
import boundary.TelaPreRegistro;
import boundary.TelaValidacao;
import controle.ControleBoletim;
import controle.ControleDiligencia;
import controle.ControleInquerito;
import controle.ControlePreRegistro;
import excecoes.DadoInvalidoException;
import pessoas.Cidadao;
import pessoas.Delegado;
import pessoas.Escrivao;
import pessoas.Investigador;
import registros.BoletimOcorrencia;
import registros.InqueritoPolicial;
import registros.PreRegistro;
import registros.RelatorioFinal;
import java.util.Date;

public class Main {
    public static void main(String[] args) {
        try {
            ControlePreRegistro controlePreRegistro = new ControlePreRegistro();
            ControleBoletim controleBoletim = new ControleBoletim();
            ControleInquerito controleInquerito = new ControleInquerito();
            ControleDiligencia controleDiligencia = new ControleDiligencia();

            TelaPreRegistro telaPreRegistro = new TelaPreRegistro(controlePreRegistro);
            TelaAcompanhar telaAcompanhar = new TelaAcompanhar(controlePreRegistro);
            TelaValidacao telaValidacao = new TelaValidacao(controleBoletim);
            TelaInquerito telaInquerito = new TelaInquerito(controleInquerito);
            TelaDiligencia telaDiligencia = new TelaDiligencia(controleDiligencia);

            Cidadao cidadao = new Cidadao("Maria", "maria", "123", "000.000.000-00", "Professora");
            Escrivao escrivao = new Escrivao("Joao", "joao", "456");
            Delegado delegado = new Delegado("Ana", "ana", "789");
            Investigador investigador = new Investigador("Carlos", "carlos", "101");

            cidadao.logar("maria", "123");

            PreRegistro preRegistro = telaPreRegistro.solicitarRegistro(cidadao, "Celular furtado na praca central");
            telaAcompanhar.consultarStatus(preRegistro);

            telaValidacao.solicitarCorrecao(preRegistro);
            telaAcompanhar.consultarStatus(preRegistro);

            telaValidacao.validar(preRegistro);
            telaAcompanhar.consultarStatus(preRegistro);

            BoletimOcorrencia boletim = telaValidacao.gerarBoletim(preRegistro, escrivao, 1001, "Furto");
            InqueritoPolicial inquerito = telaInquerito.instaurar(boletim, delegado, 1);
            inquerito.adicionarInvestigador(investigador);

            telaDiligencia.registrarDiligencia(inquerito, new Date(), true, "Depoimento da vitima");
            telaDiligencia.anexarProva(inquerito, "Video da camera de seguranca");
            telaDiligencia.anexarLaudo(inquerito, "Pericia em celular");

            RelatorioFinal relatorio = telaInquerito.emitirRelatorio(inquerito);
            //essa parte foi DECORADA com IA senhorita monicky.
            //temos que adicionar uso de terminal, esse pre uso é para funcionar como teste. ja que eu tinha que testar varias vezes tem dados pre alocados.
            System.out.println("--- Resumo ---");
            System.out.println("Boletim protocolo: " + boletim.getProtocolo());
            System.out.println("Inquerito id: " + inquerito.getId());
            System.out.println("Investigadores: " + inquerito.getInvestigadores().size());
            System.out.println("Oitivas: " + inquerito.getOitivas().size());
            System.out.println("Provas: " + inquerito.getProvas().size());
            System.out.println("Laudos: " + inquerito.getLaudos().size());
            System.out.println("Relatorio emitido em: " + relatorio.getData_emissao());
        } catch (DadoInvalidoException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
