package notificacao.canal;

import notificacao.modelo.Notificacao;

/**
 * "Produto" do Factory Method.
 * Todo canal de envio (e-mail, SMS, push...) implementa esta interface,
 * então o resto do sistema não precisa saber qual canal está usando.
 */
public interface CanalNotificacao {

    /**
     * Tenta entregar a notificação.
     *
     * @return true se o envio deu certo, false se falhou
     */
    boolean enviar(Notificacao notificacao);

    /** Nome do canal, usado nas mensagens do console. */
    String getNome();
}
