package valcatraz.comandi;

import valcatraz.Partita;
import valcatraz.io.IO;
import valcatraz.personaggi.Personaggio;
import valcatraz.posizioni.Direzione;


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
        if (this.parametro == null || this.parametro.isEmpty()) {
            this.io.stampaMessaggio("parametro non valido");
        } else if (this.parametro.trim().toLowerCase().equals("nord")) {
            if (player.sposta(Direzione.NORD)) {
                io.stampaMessaggio("Congratulazioni ti sei spostato! la tua nuova posizione è: "
                        + player.getPosizione().toString());
            } else {
                io.stampaMessaggio("spostamento vietato c'è un ostacolo prova un altra direzione!");
            }
        } else if (this.parametro.trim().toLowerCase().equals("sud")) {
            if (player.sposta(Direzione.SUD)) {
                io.stampaMessaggio("Congratulazioni ti sei spostato! la tua nuova posizione è: "
                        + player.getPosizione().toString());
            } else {
                io.stampaMessaggio("spostamento vietato c'è un ostacolo prova un altra direzione!");
            }
        } else if (this.parametro.trim().toLowerCase().equals("est")) {
            if (player.sposta(Direzione.EST)) {
                io.stampaMessaggio("Congratulazioni ti sei spostato! la tua nuova posizione è: "
                        + player.getPosizione().toString());
            } else {
                io.stampaMessaggio("spostamento vietato c'è un ostacolo prova un altra direzione!");
            }
        } else if (this.parametro.trim().toLowerCase().equals("ovest")) {
            if (player.sposta(Direzione.OVEST)) {
                io.stampaMessaggio("Congratulazioni ti sei spostato! la tua nuova posizione è: "
                        + player.getPosizione().toString());
            } else {
                io.stampaMessaggio("spostamento vietato c'è un ostacolo prova un altra direzione!");
            }
        }
    }

}
