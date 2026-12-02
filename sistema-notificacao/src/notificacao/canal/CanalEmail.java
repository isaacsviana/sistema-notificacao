package notificacao.canal;

import notificacao.modelo.Notificacao;

/**
 * Produto concreto: envio por e-mail.
 * O envio é simulado no console, mas é aqui que ficaria a chamada ao servidor SMTP.
 */
public class CanalEmail implements CanalNotificacao {

    private final String servidorSmtp;

    public CanalEmail(String servidorSmtp) {
        this.servidorSmtp = servidorSmtp;
    }

    @Override
    public boolean enviar(Notificacao notificacao) {
        String email = notificacao.getDestinatario().getEmail();

        // Sem um e-mail válido não tem como enviar
        if (email == null || !email.contains("@")) {
            return false;
        }

        System.out.println("   [E-MAIL via " + servidorSmtp + "] Para: " + email);
        System.out.println("   Assunto: " + notificacao.getTitulo());
        System.out.println("   Corpo: " + notificacao.getMensagem());
        return true;
    }

    @Override
    public String getNome() {
        return "E-mail";
    }
}
