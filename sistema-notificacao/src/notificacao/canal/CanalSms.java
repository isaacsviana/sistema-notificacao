package notificacao.canal;

import notificacao.modelo.Notificacao;

/**
 * Produto concreto: envio por SMS.
 * O parâmetro "falhasSimuladas" serve só para a demonstração: ele faz as
 * primeiras tentativas falharem, imitando uma operadora instável.
 */
public class CanalSms implements CanalNotificacao {

    private static final int LIMITE_CARACTERES = 160;

    private final String operadora;
    private int falhasSimuladas;

    public CanalSms(String operadora, int falhasSimuladas) {
        this.operadora = operadora;
        this.falhasSimuladas = falhasSimuladas;
    }

    @Override
    public boolean enviar(Notificacao notificacao) {
        String telefone = notificacao.getDestinatario().getTelefone();

        // Sem telefone cadastrado não tem como enviar
        if (telefone == null || telefone.isBlank()) {
            return false;
        }

        // Simula a operadora fora do ar nas primeiras tentativas
        if (falhasSimuladas > 0) {
            falhasSimuladas--;
            System.out.println("   [SMS via " + operadora + "] Operadora indisponível.");
            return false;
        }

        // SMS não tem assunto e tem limite de tamanho, então o texto é adaptado
        String texto = notificacao.getTitulo() + ": " + notificacao.getMensagem();
        if (texto.length() > LIMITE_CARACTERES) {
            texto = texto.substring(0, LIMITE_CARACTERES - 3) + "...";
        }

        System.out.println("   [SMS via " + operadora + "] Para: " + telefone);
        System.out.println("   Texto: " + texto);
        return true;
    }

    @Override
    public String getNome() {
        return "SMS";
    }
}
