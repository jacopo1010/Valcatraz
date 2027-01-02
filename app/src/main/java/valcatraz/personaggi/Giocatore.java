package valcatraz.personaggi;

import java.util.Objects;

import valcatraz.costruzioni.Edificio;
import valcatraz.costruzioni.Progetto;
import valcatraz.inventario.Inventario;
import valcatraz.oggetti.Attrezzo;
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
     * pongo attrezzoInMano = null poiché all'inizio di una partita
     * il player non ha nulla!
     */

    public Giocatore(String name, Posizione posizione, Mondo mondo) {
        super(name, VITA, posizione, mondo);
        this.attrezzoInMano = null;
        this.inventario = new Inventario();
    }

    @Override
    public ElementoNaturale mena(ElementoNaturale elementoNaturale) {
        if (elementoNaturale != null) {
            if (this.attrezzoInMano == null) {
                elementoNaturale.subisciDanno(1);
            } else if (this.attrezzoInMano.isRotto()) {
                this.inventario.removeOggetto(attrezzoInMano);
                this.attrezzoInMano = null;
            } else {
                elementoNaturale.subisciDanno(this.attrezzoInMano.getDanno());
                this.attrezzoInMano.subisciUsuraDaUtilizzo(1);
            }
            return elementoNaturale;
        }
        return null;
    }

    @Override
    public Personaggio mena(Personaggio personaggio) {
        if (personaggio != null) {
            if (this.attrezzoInMano == null) {
                personaggio.subisciDanno(1);
            } else if (this.attrezzoInMano.isRotto()) {
                this.inventario.removeOggetto(attrezzoInMano);
                this.attrezzoInMano = null;
            } else {
                personaggio.subisciDanno(this.attrezzoInMano.getDanno());
                this.attrezzoInMano.subisciUsuraDaUtilizzo(1);
            }
            return personaggio;
        }
        return null;
    }

    /* da completare! */
    public Edificio costruisci(Progetto progetto){
        return null;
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
