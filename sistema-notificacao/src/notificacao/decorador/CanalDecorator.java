package notificacao.decorador;

import notificacao.canal.CanalNotificacao;
import notificacao.modelo.Notificacao;

/**
 * Base do padrão Decorator.
 * Um decorador também é um CanalNotificacao, mas guarda outro canal "embrulhado"
 * e repassa as chamadas para ele. As subclasses acrescentam comportamento
 * antes ou depois desse repasse.
 */
public abstract class CanalDecorator implements CanalNotificacao {

    protected final CanalNotificacao canal;

    protected CanalDecorator(CanalNotificacao canal) {
        this.canal = canal;
    }

    @Override
    public boolean enviar(Notificacao notificacao) {
        return canal.enviar(notificacao);
    }

    @Override
    public String getNome() {
        return canal.getNome();
    }
}
