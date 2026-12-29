package valcatraz.comandi;

import valcatraz.Partita;
import valcatraz.io.IO;
import valcatraz.personaggi.Giocatore;

/**
 * ComandoMena
 */
public class ComandoMena implements Comando {
     
    private IO io;
    private String parametro;


    public ComandoMena(IO io, String parametro) {
        this.io = io;
        this.parametro = parametro;
    }

    @Override
    public void esegui(Partita partita) {
       Giocatore player = partita.getMondo().getPlayer();
       if(player != null){
          player.mena(null);
       }
    }

}
