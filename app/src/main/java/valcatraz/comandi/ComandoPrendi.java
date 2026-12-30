package valcatraz.comandi;

import java.util.List;

import valcatraz.Partita;
import valcatraz.io.IO;
import valcatraz.oggetti.Oggetto;
import valcatraz.personaggi.Giocatore;

/**
 * ComandoPrendi
 */
public class ComandoPrendi implements Comando {

    private IO io;
    private String parametro;

    public ComandoPrendi(IO io, String parametro) {
        this.io = io;
        this.parametro = parametro;
    }

    @Override
    public void esegui(Partita partita) {
        Giocatore player = partita.getMondo().getPlayer();
        if (this.parametro != null && !this.parametro.isEmpty()) {
            List<Oggetto> oggetti = partita.getMondo().getMaterialiList(this.parametro);
            if (oggetti == null) {
                this.io.stampaMessaggio("per terra non c'è nulla...");
            } else {
                if (player.getInventario().aggiungiOggetti(oggetti) == false) {
                    this.io.stampaMessaggio("Ops! hai l'inventario pieno!");
                } else {
                    partita.getMondo().rimuoviOggetti(oggetti);
                    this.io.stampaMessaggio("hai preso gli oggetti da terra!");
                }
            }
        }else{
            this.io.stampaMessaggio("parametro vuoto!");
        }
    }

}
