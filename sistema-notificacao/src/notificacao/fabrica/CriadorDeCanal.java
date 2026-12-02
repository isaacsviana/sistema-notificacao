package notificacao.fabrica;

import notificacao.canal.CanalNotificacao;
import notificacao.decorador.CanalComLog;
import notificacao.decorador.CanalComRetentativa;
import notificacao.modelo.Notificacao;
import notificacao.modelo.StatusNotificacao;

/**
 * "Criador" do padrão Factory Method.
 *
 * Esta classe sabe COMO uma notificação é enviada (com retentativa, log e
 * atualização de status), mas não sabe QUAL canal vai ser usado.
 * Essa decisão fica com as subclasses, que implementam criarCanal().
 */
public abstract class CriadorDeCanal {

    private static final int MAX_TENTATIVAS = 3;

    /**
     * FACTORY METHOD: cada subclasse devolve o canal concreto dela.
     */
    protected abstract CanalNotificacao criarCanal();

    /**
     * Lógica comum a todos os canais. Repare que aqui não aparece nenhum
     * "new CanalEmail()" ou "new CanalSms()": o código só conhece a interface.
     */
    public boolean notificar(Notificacao notificacao) {
        // 1. Pede o canal para a subclasse (factory method)
        CanalNotificacao canal = criarCanal();

        // 2. Acrescenta retentativa e log em volta do canal (Decorator)
        canal = new CanalComRetentativa(canal, MAX_TENTATIVAS);
        canal = new CanalComLog(canal);

        // 3. Envia e atualiza o status da notificação
        boolean enviado = canal.enviar(notificacao);
        notificacao.setStatus(enviado
                ? StatusNotificacao.ENVIADA
                : StatusNotificacao.FALHA);
        return enviado;
    }
}
