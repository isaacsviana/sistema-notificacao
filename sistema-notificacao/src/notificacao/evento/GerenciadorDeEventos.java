package notificacao.evento;

import java.util.ArrayList;
import java.util.List;

/**
 * "Sujeito" do padrão Observer.
 * Os outros módulos do sistema publicam eventos aqui, sem saber quem está ouvindo.
 */
public class GerenciadorDeEventos {

    private final List<OuvinteDeEvento> ouvintes = new ArrayList<>();

    public void inscrever(OuvinteDeEvento ouvinte) {
        ouvintes.add(ouvinte);
    }

    public void remover(OuvinteDeEvento ouvinte) {
        ouvintes.remove(ouvinte);
    }

    /** Avisa todos os ouvintes inscritos de que o evento aconteceu. */
    public void publicar(Evento evento) {
        for (OuvinteDeEvento ouvinte : ouvintes) {
            ouvinte.aoOcorrer(evento);
        }
    }
}
