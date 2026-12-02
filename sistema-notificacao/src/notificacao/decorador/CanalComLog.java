package notificacao.decorador;

import notificacao.canal.CanalNotificacao;
import notificacao.modelo.Notificacao;

/**
 * Decorador que registra no console o início e o resultado de cada envio.
 */
public class CanalComLog extends CanalDecorator {

    public CanalComLog(CanalNotificacao canal) {
        super(canal);
    }

    @Override
    public boolean enviar(Notificacao notificacao) {
        String destinatario = notificacao.getDestinatario().getNome();
        System.out.println("[LOG] Enviando \"" + notificacao.getTitulo() + "\" para "
                + destinatario + " por " + getNome());

        boolean enviado = canal.enviar(notificacao);

        System.out.println("[LOG] Resultado: " + (enviado ? "ENVIADA" : "FALHA"));
        return enviado;
    }
}
