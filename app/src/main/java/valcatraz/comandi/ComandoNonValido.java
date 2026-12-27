package valcatraz.comandi;

import valcatraz.Partita;
import valcatraz.io.IO;

/**
 * ComandoNonValido
 */
public class ComandoNonValido implements Comando{

    private IO io;

    public ComandoNonValido(IO io){
        this.io = io;
    }

    @Override
    public void esegui(Partita partita) {
       io.stampaMessaggio("comando non valido");
    }

}
