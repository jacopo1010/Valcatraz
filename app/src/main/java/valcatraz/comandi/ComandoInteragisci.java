package valcatraz.comandi;

import valcatraz.Partita;
import valcatraz.io.IO;

/**
 * ComandoInteragisci
 */
public class ComandoInteragisci implements Comando {

    private IO io;
    private String parametro;

    public ComandoInteragisci(IO io, String parametro) {
        this.io = io;
        this.parametro = parametro;
    }

    @Override
    public void esegui(Partita partita) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'esegui'");
    }

}
