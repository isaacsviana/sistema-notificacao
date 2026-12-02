package notificacao.modelo;

import java.time.LocalDateTime;

/**
 * Representa uma mensagem que será entregue a um usuário.
 * Toda notificação nasce PENDENTE e termina como ENVIADA ou FALHA.
 */
public class Notificacao {

    private final Usuario destinatario;
    private final String titulo;
    private final String mensagem;
    private final LocalDateTime dataCriacao;
    private StatusNotificacao status;

    public Notificacao(Usuario destinatario, String titulo, String mensagem) {
        this.destinatario = destinatario;
        this.titulo = titulo;
        this.mensagem = mensagem;
        this.dataCriacao = LocalDateTime.now();
        this.status = StatusNotificacao.PENDENTE;
    }

    public Usuario getDestinatario() {
        return destinatario;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getMensagem() {
        return mensagem;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public StatusNotificacao getStatus() {
        return status;
    }

    public void setStatus(StatusNotificacao status) {
        this.status = status;
    }
}
