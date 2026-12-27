package valcatraz.comandi;

import valcatraz.Partita;
import valcatraz.io.IO;
import valcatraz.personaggi.Personaggio;
import valcatraz.posizioni.Direzione;
import valcatraz.terreno.Mondo;

/**
 * ComandoVai
 */
public class ComandoVai implements Comando {

    private IO io;
    private String parametro;

    public ComandoVai(IO io, String parametro) {
        this.io = io;
        this.parametro = parametro;
    }

    @Override
    public void esegui(Partita partita) {
        Personaggio player = partita.getMondo().getPlayer();
        if (this.parametro.trim().toLowerCase().equals("nord")) {
            player.sposta(Direzione.NORD);
        } else if (this.parametro.trim().toLowerCase().equals("sud")) {
            player.sposta(Direzione.SUD);
        } else if (this.parametro.trim().toLowerCase().equals("est")) {
            player.sposta(Direzione.EST);
        } else {
            player.sposta(Direzione.OVEST);
        }
    }

}
