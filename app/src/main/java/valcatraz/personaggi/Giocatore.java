package valcatraz.personaggi;

import java.util.Objects;

import valcatraz.inventario.Inventario;
import valcatraz.oggetti.Attrezzo;
import valcatraz.posizioni.Direzione;
import valcatraz.posizioni.Posizione;
import valcatraz.terreno.ElementoNaturale;
import valcatraz.terreno.Mondo;

public class Giocatore extends Personaggio {

    private final static int VITA = 10;
    private Inventario inventario;
    private Attrezzo attrezzoInMano;

    /**
     * 
     * @param name
     * @param posizione
     * @param mondo
     * 
     *                  pongo attrezzoInMano = null poiché all'inizio di una partita
     *                  il player non ha nulla!
     */

    public Giocatore(String name, Posizione posizione, Mondo mondo) {
        super(name, VITA, posizione, mondo);
        this.attrezzoInMano = null;
        this.inventario = new Inventario();
    }

    @Override
    public void mena(Direzione direzione) {
        /* 1) Ora prima calcolo la nuova posizione */
        Posizione nuova = this.getPosizione().creaNuovaPosizioneSpostata(direzione);
        /* 2) chiedo al mondo se la posizione è occupata effettivamente da qualcuno */
        if (this.getMondo().isPosizioneOccupata(nuova)) {
            /*
             * 3) cerco di capire se la posizione è occupata da un personaggio o un elemento
             * naturale
             */
            Personaggio p = this.getMondo().getPersonaggio(nuova);
            ElementoNaturale elem = this.getMondo().getElementoNaturale(nuova);
            if (p != null && elem == null) {
                if (this.attrezzoInMano == null) {
                    p.subisciDanno(1);
                } else {
                    p.subisciDanno(this.attrezzoInMano.getDanno());
                }
            } else {
                if (this.attrezzoInMano == null) {
                    elem.subisciDanno(1);
                } else {
                    elem.subisciDanno(this.attrezzoInMano.getDanno());
                }
            }
        }
    }

    public Attrezzo getAttrezzoInMano() {
        return attrezzoInMano;
    }

    public void setAttrezzoInMano(Attrezzo attrezzoInMano) {
        this.attrezzoInMano = attrezzoInMano;
    }

    public Inventario getInventario() {
        return inventario;
    }

    public void setInventario(Inventario inventario) {
        this.inventario = inventario;
    }

    @Override
    public String toString() {
        return "Giocatore [name=" + this.getName() + ", vita=" + VITA + "]";
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.getId());
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || this.getClass() != obj.getClass())
            return false;
        Giocatore other = (Giocatore) obj;
        return this.getId().equals(other.getId());
    }

}
