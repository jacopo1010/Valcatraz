package valcatraz.comandi;

import valcatraz.Partita;
import valcatraz.io.IO;

/**
 * ComandoPosa
 */
public class ComandoPosa implements Comando{

    private IO io;
    private String parametro;

    public ComandoPosa(String parametro, IO io) {
        this.io = io;
        this.parametro = parametro;
    }

    @Override
    public void esegui(Partita partita) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'esegui'");
    }

}
