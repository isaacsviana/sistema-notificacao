package notificacao;

import notificacao.evento.Evento;
import notificacao.evento.GerenciadorDeEventos;
import notificacao.fabrica.CriadorCanalEmail;
import notificacao.fabrica.CriadorCanalPush;
import notificacao.fabrica.CriadorCanalSms;
import notificacao.modelo.Notificacao;
import notificacao.modelo.TipoCanal;
import notificacao.modelo.Usuario;
import notificacao.servico.ServicoNotificacao;

/**
 * Prova de conceito em console do Sistema de Notificação.
 */
public class Main {

    public static void main(String[] args) {
        // 1. Monta o serviço e cadastra um criador para cada canal.
        //    É o único lugar do sistema que conhece as classes concretas.
        ServicoNotificacao servico = new ServicoNotificacao();
        servico.registrarCriador(TipoCanal.EMAIL, new CriadorCanalEmail("smtp.loja.com.br"));
        // O SMS é criado com 1 falha simulada, para demonstrar a retentativa
        servico.registrarCriador(TipoCanal.SMS, new CriadorCanalSms("OperadoraX", 1));
        servico.registrarCriador(TipoCanal.PUSH, new CriadorCanalPush("Firebase"));

        // 2. O serviço passa a ouvir os eventos do sistema
        GerenciadorDeEventos eventos = new GerenciadorDeEventos();
        eventos.inscrever(servico);

        // 3. Usuários de exemplo, cada um com um canal preferido
        Usuario ana = new Usuario("Ana", "ana@email.com", "(88) 99999-1111", "token-ana-123", TipoCanal.EMAIL);
        Usuario bruno = new Usuario("Bruno", "bruno@email.com", "(88) 99999-2222", "token-bruno-456", TipoCanal.SMS);
        Usuario carla = new Usuario("Carla", "carla@email.com", "(88) 99999-3333", "token-carla-789", TipoCanal.PUSH);
        Usuario diego = new Usuario("Diego", "diego@email.com", "(88) 99999-4444", "", TipoCanal.PUSH); // sem o app

        // 4. Outros módulos publicam eventos; o serviço cuida do resto
        titulo("Cenário 1: e-mail (canal preferido da Ana)");
        eventos.publicar(new Evento("Pedido confirmado", "Seu pedido #1042 foi confirmado.", ana));

        titulo("Cenário 2: SMS com falha na primeira tentativa (Bruno)");
        eventos.publicar(new Evento("Código de verificação", "Seu código é 481516.", bruno));

        titulo("Cenário 3: push (canal preferido da Carla)");
        eventos.publicar(new Evento("Promoção", "Frete grátis só hoje!", carla));

        titulo("Cenário 4: push para usuário sem dispositivo (Diego)");
        eventos.publicar(new Evento("Promoção", "Frete grátis só hoje!", diego));

        titulo("Cenário 5: envio direto por um canal específico");
        servico.enviar(diego, "Promoção", "Frete grátis só hoje!", TipoCanal.EMAIL);

        // 5. Histórico com o status final de cada notificação
        titulo("Histórico de notificações");
        for (Notificacao n : servico.getHistorico()) {
            System.out.println(n.getStatus() + " | " + n.getDestinatario().getNome() + " | " + n.getTitulo());
        }
    }

    private static void titulo(String texto) {
        System.out.println();
        System.out.println("=== " + texto + " ===");
    }
}
