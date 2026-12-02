package notificacao.evento;

/**
 * "Observador" do padrão Observer.
 * Quem quiser ser avisado dos eventos do sistema implementa esta interface.
 */
public interface OuvinteDeEvento {

    void aoOcorrer(Evento evento);
}
