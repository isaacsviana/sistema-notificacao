package notificacao.canal;

import notificacao.modelo.Notificacao;

/**
 * Produto concreto: notificação push para o aplicativo do celular.
 */
public class CanalPush implements CanalNotificacao {

    private final String provedor;

    public CanalPush(String provedor) {
        this.provedor = provedor;
    }

    @Override
    public boolean enviar(Notificacao notificacao) {
        String token = notificacao.getDestinatario().getTokenDispositivo();

        // Usuário sem o app instalado não tem token, então o push não chega
        if (token == null || token.isBlank()) {
            return false;
        }

        System.out.println("   [PUSH via " + provedor + "] Dispositivo: " + token);
        System.out.println("   Título: " + notificacao.getTitulo());
        System.out.println("   Mensagem: " + notificacao.getMensagem());
        return true;
    }

    @Override
    public String getNome() {
        return "Push";
    }
}
