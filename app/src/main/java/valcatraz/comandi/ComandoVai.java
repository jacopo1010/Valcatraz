package valcatraz.comandi;

import valcatraz.Partita;
import valcatraz.io.IO;
import valcatraz.personaggi.Personaggio;
import valcatraz.posizioni.Direzione;
import valcatraz.posizioni.Posizione;
import valcatraz.utils.TraduttoreDiDirezioni;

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
        Direzione d = TraduttoreDiDirezioni.traduciDirezione(this.parametro);
        if (d == null) {
            this.io.stampaMessaggio("parametro non valido");
        } else {
            Posizione nuova = player.getPosizione().creaNuovaPosizioneSpostata(d);
            if(!partita.getMondo().isPosizioneOccupata(nuova)){
               player.sposta(d);
               this.io.stampaMessaggio("Spostamento eseguito ora ti trovi in: " + player.getPosizione().toString());
            }else{
                this.io.stampaMessaggio("Spostamento non valido hai un ostacolo davanti a te!");
            }
        }
    }

}
