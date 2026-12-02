package notificacao.servico;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import notificacao.evento.Evento;
import notificacao.evento.OuvinteDeEvento;
import notificacao.fabrica.CriadorDeCanal;
import notificacao.modelo.Notificacao;
import notificacao.modelo.StatusNotificacao;
import notificacao.modelo.TipoCanal;
import notificacao.modelo.Usuario;

/**
 * Ponto de entrada do módulo de notificação.
 * Recebe os eventos do sistema (é um ouvinte), monta a notificação e
 * entrega para o criador do canal que o usuário prefere.
 */
public class ServicoNotificacao implements OuvinteDeEvento {

    // Um criador para cada tipo de canal cadastrado
    private final Map<TipoCanal, CriadorDeCanal> criadores = new EnumMap<>(TipoCanal.class);

    // Histórico de tudo que já passou pelo serviço
    private final List<Notificacao> historico = new ArrayList<>();

    /**
     * Cadastra um canal no serviço. Para o sistema ganhar um canal novo
     * basta chamar este método com o criador dele.
     */
    public void registrarCriador(TipoCanal tipo, CriadorDeCanal criador) {
        criadores.put(tipo, criador);
    }

    /** Chamado pelo GerenciadorDeEventos sempre que um evento é publicado. */
    @Override
    public void aoOcorrer(Evento evento) {
        enviar(evento.getUsuario(), evento.getTipo(), evento.getDescricao());
    }

    /** Envia pelo canal preferido do usuário. */
    public Notificacao enviar(Usuario usuario, String titulo, String mensagem) {
        return enviar(usuario, titulo, mensagem, usuario.getCanalPreferido());
    }

    /** Envia por um canal específico. */
    public Notificacao enviar(Usuario usuario, String titulo, String mensagem,
                              TipoCanal tipo) {
        Notificacao notificacao = new Notificacao(usuario, titulo, mensagem);
        historico.add(notificacao);

        CriadorDeCanal criador = criadores.get(tipo);
        if (criador == null) {
            System.out.println("[ERRO] Nenhum canal cadastrado para " + tipo);
            notificacao.setStatus(StatusNotificacao.FALHA);
            return notificacao;
        }

        // O serviço não sabe qual canal concreto está por trás do criador
        criador.notificar(notificacao);
        return notificacao;
    }

    public List<Notificacao> getHistorico() {
        return Collections.unmodifiableList(historico);
    }
}
