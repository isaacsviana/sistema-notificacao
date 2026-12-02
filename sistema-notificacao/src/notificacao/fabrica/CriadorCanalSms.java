package notificacao.fabrica;

import notificacao.canal.CanalNotificacao;
import notificacao.canal.CanalSms;

/**
 * Criador concreto: sabe montar o canal de SMS com a configuração dele.
 */
public class CriadorCanalSms extends CriadorDeCanal {

    private final String operadora;
    private final int falhasSimuladas;

    public CriadorCanalSms(String operadora, int falhasSimuladas) {
        this.operadora = operadora;
        this.falhasSimuladas = falhasSimuladas;
    }

    @Override
    protected CanalNotificacao criarCanal() {
        return new CanalSms(operadora, falhasSimuladas);
    }
}
