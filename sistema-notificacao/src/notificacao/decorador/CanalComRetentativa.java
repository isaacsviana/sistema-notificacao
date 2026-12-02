package notificacao.decorador;

import notificacao.canal.CanalNotificacao;
import notificacao.modelo.Notificacao;

/**
 * Decorador que tenta enviar de novo quando o canal falha.
 * Funciona com qualquer canal, sem precisar mexer no código dele.
 */
public class CanalComRetentativa extends CanalDecorator {

    private final int maxTentativas;

    public CanalComRetentativa(CanalNotificacao canal, int maxTentativas) {
        super(canal);
        this.maxTentativas = maxTentativas;
    }

    @Override
    public boolean enviar(Notificacao notificacao) {
        for (int tentativa = 1; tentativa <= maxTentativas; tentativa++) {
            System.out.println("   Tentativa " + tentativa + " de " + maxTentativas + "...");

            if (canal.enviar(notificacao)) {
                return true;
            }
        }
        return false;
    }
}
