package valcatraz.comandi;

import valcatraz.Partita;
import valcatraz.costruzioni.Edificio;
import valcatraz.costruzioni.Progetto;
import valcatraz.io.IO;
import valcatraz.personaggi.Giocatore;

/**
 * ComandoCostruisci
 */
public class ComandoCostruisci implements Comando {

    private IO io;
    private String parametro;

    public ComandoCostruisci(IO io, String parametro) {
        this.io = io;
        this.parametro = parametro;
    }

    /* BOZZA DA COMPLETARE */

    @Override
    public void esegui(Partita partita) {
         Giocatore player = partita.getMondo().getPlayer();
        if (this.parametro != null || !this.parametro.isEmpty()) {
            Progetto progetto = partita.getCatalogo().getProgetto(this.parametro);
            if (progetto != null) {
                Progetto delPlayer = player.getInventario().getProgetto(progetto);
                if(delPlayer == null){
                    this.io.stampaMessaggio("Mi dispiace ma non hai il progetto! per cui non puoi costruire");
                }else{
                    Edificio edificio = player.costruisci(delPlayer);
                    if(partita.getMondo().addEdificio(edificio))
                        this.io.stampaMessaggio("complimenti hai costruito un edificio!");
                    else
                        this.io.stampaMessaggio("La posizione è già occupata costruisci da un altra parte!");
                }
            }else{
                this.io.stampaMessaggio("Progetto inesistente!");
            }
        }
    }

}
