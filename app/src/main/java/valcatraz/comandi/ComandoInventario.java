package valcatraz.comandi;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import valcatraz.Partita;
import valcatraz.io.IO;
import valcatraz.oggetti.Oggetto;
import valcatraz.personaggi.Giocatore;

/**
 * ComandoInventario
 */
public class ComandoInventario implements Comando {

    private IO io;

    public ComandoInventario(IO io) {
        this.io = io;
    }

    @Override
    public void esegui(Partita partita) {
        Giocatore player = partita.getMondo().getPlayer();
        this.io.stampaMessaggio("Nel tuo inventario c'è: ");
        List<Oggetto> inventario = new ArrayList<>(player.getInventario().getOggetti());
        if (inventario == null || inventario.isEmpty()) {
            this.io.stampaMessaggio("l'inventario è vuoto!");
        } else {
            Collections.sort(inventario, new Comparator<Oggetto>() {

                @Override
                public int compare(Oggetto arg0, Oggetto arg1) {
                    return arg0.getId().compareTo(arg1.getId());
                }

            });

            for (Oggetto posseduto : inventario) {
                this.io.stampaMessaggio(posseduto.toString());
            }
        }
        if(player.getAttrezzoInMano() != null)
        this.io.stampaMessaggio("mentre in mano hai: " + player.getAttrezzoInMano().toString() + " utilizzi rimanenti: " + player.getAttrezzoInMano().getNumeroUtilizzi());
    }

}
