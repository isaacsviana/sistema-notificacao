package notificacao.fabrica;

import notificacao.canal.CanalEmail;
import notificacao.canal.CanalNotificacao;

/**
 * Criador concreto: sabe montar o canal de e-mail com a configuração dele.
 */
public class CriadorCanalEmail extends CriadorDeCanal {

    private final String servidorSmtp;

    public CriadorCanalEmail(String servidorSmtp) {
        this.servidorSmtp = servidorSmtp;
    }

    @Override
    protected CanalNotificacao criarCanal() {
        return new CanalEmail(servidorSmtp);
    }
}
