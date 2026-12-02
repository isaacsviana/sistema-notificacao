package notificacao.evento;

import notificacao.modelo.Usuario;

/**
 * Algo que aconteceu no sistema e que interessa a um usuário
 * (pedido confirmado, código de verificação gerado, promoção nova...).
 */
public class Evento {

    private final String tipo;
    private final String descricao;
    private final Usuario usuario;

    public Evento(String tipo, String descricao, Usuario usuario) {
        this.tipo = tipo;
        this.descricao = descricao;
        this.usuario = usuario;
    }

    public String getTipo() {
        return tipo;
    }

    public String getDescricao() {
        return descricao;
    }

    public Usuario getUsuario() {
        return usuario;
    }
}
