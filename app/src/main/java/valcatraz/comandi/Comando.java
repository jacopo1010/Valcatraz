package valcatraz.comandi;

import valcatraz.Partita;
import valcatraz.io.IO;

public interface Comando {

    void esegui(Partita partita,IO io);
}
