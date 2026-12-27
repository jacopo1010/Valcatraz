package valcatraz.comandi;

import valcatraz.Partita;
import valcatraz.io.IO;

/**
 * ComandoAiuto
 */
public class ComandoAiuto implements Comando{

    private IO io;

    public ComandoAiuto(IO io){
        this.io = io;
    }

    @Override
    public void esegui(Partita partita) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'esegui'");
    }

}
