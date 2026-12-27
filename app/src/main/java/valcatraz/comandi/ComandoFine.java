package valcatraz.comandi;

import valcatraz.Partita;
import valcatraz.io.IO;

/**
 * ComandoFine
 */
public class ComandoFine implements Comando{

    private IO io;

    public ComandoFine(IO io){
        this.io = io;
    }


    @Override
    public void esegui(Partita partita) {
        partita.setFinished(true);
        io.stampaMessaggio("Hai terminato la partita!");
    }



}
