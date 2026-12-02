package notificacao.modelo;

/**
 * Destinatário das notificações.
 * Guarda os dados de contato de cada canal e qual canal o usuário prefere.
 */
public class Usuario {

    private final String nome;
    private final String email;
    private final String telefone;
    private final String tokenDispositivo;
    private TipoCanal canalPreferido;

    public Usuario(String nome, String email, String telefone,
                   String tokenDispositivo, TipoCanal canalPreferido) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.tokenDispositivo = tokenDispositivo;
        this.canalPreferido = canalPreferido;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getTokenDispositivo() {
        return tokenDispositivo;
    }

    public TipoCanal getCanalPreferido() {
        return canalPreferido;
    }

    public void setCanalPreferido(TipoCanal canalPreferido) {
        this.canalPreferido = canalPreferido;
    }
}
