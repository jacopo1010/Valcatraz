package valcatraz.terreno;

import java.util.HashMap;
import java.util.Map;

import valcatraz.personaggi.Personaggio;
import valcatraz.posizioni.Posizione;

public class Mondo {

    private Map<Posizione, Personaggio> personaggi;
    private Map<Posizione, ElementoNaturale> elementiNaturali;

    public Mondo() {
        this.personaggi = new HashMap<>();
        this.elementiNaturali = new HashMap<>();
    }

    public boolean aggiungiElementoNaturale(ElementoNaturale elem) {
        /*
         * se la casella nel mondo è libera (non c'è nessun elemento allora lo
         * posiziono)
         */
        if (this.isPosizioneOccupata(elem.getPosizione()))
            return false;
        this.elementiNaturali.put(elem.getPosizione(), elem);
        return true;
    }

    public ElementoNaturale getElementoNaturale(ElementoNaturale elem) {
        return this.elementiNaturali.get(elem.getPosizione());
    }

    public boolean aggiungiPersonaggio(Personaggio personaggio) {
        /*
         * se la casella nel mondo è libera (non c'è nessun elemento allora lo
         * posiziono) stesso ragionamento di prima
         */
        if (this.isPosizioneOccupata(personaggio.getPosizione()))
            return false;
        this.personaggi.put(personaggio.getPosizione(), personaggio);
        return true;
    }

    public Personaggio getPersonaggio(Personaggio personaggio) {
        return this.personaggi.get(personaggio.getPosizione());
    }

    public boolean eliminaPersonaggio(Personaggio personaggio){
        return this.personaggi.remove(personaggio.getPosizione(),personaggio);
    }

    public boolean isPosizioneOccupata(Posizione posizione) {
        if (this.elementiNaturali.containsKey(posizione) || this.personaggi.containsKey(posizione))
            return true;
        else
            return false;
    }

}
