package valcatraz.comandi;

import java.util.List;

import valcatraz.Partita;
import valcatraz.io.IO;
import valcatraz.oggetti.Materiale;
import valcatraz.oggetti.Oggetto;
import valcatraz.personaggi.Giocatore;

/**
 * ComandoPrendi
 */
public class ComandoPrendi implements Comando{

    private IO io;
    private String parametro;

    public ComandoPrendi(IO io,String parametro) {
        this.io = io;
        this.parametro = parametro;
    }

    @Override
    public void esegui(Partita partita) {
        Giocatore player = partita.getMondo().getPlayer();
        List<Materiale> oggetti = partita.getMondo().getMaterialiList(new String("ciao"));
    }

}
