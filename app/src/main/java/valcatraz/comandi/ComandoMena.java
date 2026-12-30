package valcatraz.comandi;

import java.util.List;

import valcatraz.Partita;
import valcatraz.io.IO;
import valcatraz.oggetti.Materiale;
import valcatraz.personaggi.Giocatore;
import valcatraz.personaggi.Personaggio;
import valcatraz.posizioni.Direzione;
import valcatraz.posizioni.Posizione;
import valcatraz.terreno.ElementoNaturale;
import valcatraz.utils.TraduttoreDiDirezioni;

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
        Direzione d = TraduttoreDiDirezioni.traduciDirezione(this.parametro);
        if (d != null) {
            /* 1) Ora prima calcolo la nuova posizione */
            Posizione nuova = player.getPosizione().creaNuovaPosizioneSpostata(d);
            /* 2) chiedo al mondo se la posizione è occupata effettivamente da qualcuno */
            if (partita.getMondo().isPosizioneOccupata(nuova)) {
                /*
                 * 3) cerco di capire se la posizione è occupata da un personaggio o un elemento
                 * naturale
                 */
                Personaggio p = partita.getMondo().getPersonaggio(nuova);
                ElementoNaturale elem = partita.getMondo().getElementoNaturale(nuova);
                if (p != null && elem == null) {
                    Personaggio menato = player.mena(p);
                    if (menato != null)
                        this.io.stampaMessaggio(
                                "hai picchiato: " + menato.getName() + " ora la sua vita sta a: " + menato.getVita());
                    if (menato.getVita() == 0) {
                        partita.getMondo().eliminaPersonaggio(p);
                        this.io.stampaMessaggio(
                                "hai ucciso: " + menato.getName() + " controlla se ha rilasciato qualcosa!");
                    }
                } else {
                    ElementoNaturale menato = player.mena(elem);
                    if (menato != null) {
                        this.io.stampaMessaggio(
                                "hai picchiato: " + menato.getNome() + " ora la sua vita sta a: " + menato.getVita());
                        if (menato.getVita() == 0) {
                            List<Materiale> rilasciati = menato.rilasciaMateriali();
                            partita.getMondo().eliminaElementiNaturali(menato);
                            this.io.stampaMessaggio(
                                    "hai distrutto: " + menato.getNome() + " che ha rilasciato: " + rilasciati.forEach(Materiale::toString));
                        }
                    }
                }
            } else {
                this.io.stampaMessaggio("Non c'è nulla da colpire in questa direzione!");
            }
        } else {
            this.io.stampaMessaggio("parametro errato!");
        }
    }

    

}
