package valcatraz.comandi;

import valcatraz.io.IO;

public interface FabbricaDiComandi {

   Comando costruisciComando(String comando,IO io);

}
