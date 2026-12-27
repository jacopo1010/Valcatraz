package valcatraz.comandi;

import valcatraz.Partita;
import valcatraz.io.IO;

/**
 * ComandoInventario
 */
public class ComandoInventario implements Comando{
    
    private IO io;

    public ComandoInventario(IO io) {
        this.io = io;
    }

    @Override
    public void esegui(Partita partita) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'esegui'");
    }

}
