package valcatraz.comandi;

import valcatraz.Partita;
import valcatraz.io.IO;

/**
 * ComandoPrendi
 */
public class ComandoPrendi implements Comando{

    private IO io;
    
    public ComandoPrendi(IO io) {
        this.io = io;
    }

    @Override
    public void esegui(Partita partita) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'esegui'");
    }

}
