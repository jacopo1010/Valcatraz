package valcatraz.comandi;

import java.util.Scanner;

import valcatraz.io.IO;

public class FabbricaDiComandiImpl implements FabbricaDiComandi {

    @Override
    public Comando costruisciComando(String istruzione, IO io) {
        Scanner scannerDiParole = new Scanner(istruzione);
        String nomeComando = null;
        String parametro = null;
        Comando comando = null;
        if (scannerDiParole.hasNext())
            nomeComando = scannerDiParole.next(); // prima parola: nome del comando
        if (scannerDiParole.hasNext())
            parametro = scannerDiParole.next(); // seconda parola: eventuale param.
        scannerDiParole.close();
        if (nomeComando != null)
            switch (nomeComando) {
                case "fine":
                    comando = new ComandoFine(io);
                    break;
                case "vai":
                    comando = new ComandoVai(io, parametro);
                    break;
                case "aiuto":
                    comando = new ComandoAiuto(io);
                    break;
                case "posa":
                    comando = new ComandoPosa(parametro, io);
                    break;
                case "inventario":
                    comando = new ComandoInventario(io);
                    break;
                case "prendi":
                    comando = new ComandoPrendi(io,parametro);
                    break;
                case "interagisci":
                    comando = new ComandoInteragisci(io, parametro);
                    break;
                case "mena":
                    comando = new ComandoMena(io, parametro);
                    break;
                case "costruisci":
                    comando = new ComandoCostruisci(io, parametro);
                    break;
                default:
                    comando = new ComandoNonValido(io);
                    break;
            }

        return comando;
    }

}
