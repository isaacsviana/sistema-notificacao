package notificacao.fabrica;

import notificacao.canal.CanalNotificacao;
import notificacao.canal.CanalPush;

/**
 * Criador concreto: sabe montar o canal de push com a configuração dele.
 */
public class CriadorCanalPush extends CriadorDeCanal {

    private final String provedor;

    public CriadorCanalPush(String provedor) {
        this.provedor = provedor;
    }

    @Override
    protected CanalNotificacao criarCanal() {
        return new CanalPush(provedor);
    }
}
