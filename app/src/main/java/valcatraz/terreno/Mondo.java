package valcatraz.terreno;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import valcatraz.costruzioni.Edificio;
import valcatraz.oggetti.Ascia;
import valcatraz.oggetti.Attrezzo;
import valcatraz.oggetti.Materiale;
import valcatraz.oggetti.Oggetto;
import valcatraz.personaggi.Giocatore;
import valcatraz.personaggi.Personaggio;
import valcatraz.posizioni.Posizione;

public class Mondo {

    private Map<Posizione, Personaggio> personaggi;
    private Map<Posizione, ElementoNaturale> elementiNaturali;
    private Map<String, List<Oggetto>> materiali;
    private Map<Posizione, Edificio> edifici;

    public Mondo() {
        this.personaggi = new HashMap<>();
        this.elementiNaturali = new HashMap<>();
        this.materiali = new HashMap<>();
        this.edifici = new HashMap<>();
        this.create();
    }

    private void create() {
        Attrezzo ascia = new Ascia();
        Giocatore player = new Giocatore("player", new Posizione(0, 0), this);
        player.setAttrezzoInMano(ascia);
        List<Materiale> materiali = List.of(new Materiale("legno", "legno di quercia"),
                new Materiale("legno", "legno di quercia"));
        ElementoNaturale albero = new ElementoNaturale(8, "albero", materiali, new Posizione(0, 2), this);
        this.aggiungiElementoNaturale(albero);
        this.aggiungiPersonaggio(player);
    }

    public Map<String, List<Oggetto>> getMateriali() {
        return materiali;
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

    public ElementoNaturale getElementoNaturale(Posizione posizione) {
        return this.elementiNaturali.get(posizione);
    }

    public void eliminaElementiNaturali(ElementoNaturale elem) {
        this.elementiNaturali.remove(elem.getPosizione());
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

    public Personaggio getPersonaggio(Posizione posizione) {
        return this.personaggi.get(posizione);
    }

    public Giocatore getPlayer() {
        for (Personaggio p : this.personaggi.values()) {
            if (p instanceof Giocatore) {
                return (Giocatore) p;
            }
        }
        return null;
    }

    public boolean eliminaPersonaggio(Personaggio personaggio) {
        return this.personaggi.remove(personaggio.getPosizione(), personaggio);
    }

    public boolean isPosizioneOccupata(Posizione posizione) {
        if (this.elementiNaturali.containsKey(posizione) || this.personaggi.containsKey(posizione) || this.edifici.containsKey(posizione))
            return true;
        else
            return false;
    }

    public void aggiungiMateriali(List<? extends Oggetto> caduti) {
        for (Oggetto caduto : caduti) {
            if (this.materiali.containsKey(caduto.getNome())) {
                this.materiali.get(caduto.getNome()).add(caduto);
            } else {
                List<Oggetto> nuovi = new ArrayList<>();
                nuovi.add(caduto);
                this.materiali.put(caduto.getNome(), nuovi);
            }
        }
    }

    public boolean rimuoviOggetti(List<? extends Oggetto> materiali) {
        if (!materiali.isEmpty() && materiali != null) {
            for (Oggetto oggetto : materiali) {
                return this.materiali.remove(oggetto.getNome(), materiali);
            }
        }
        return false;
    }

    public List<Oggetto> getMaterialiList(String materiale) {
        return this.materiali.get(materiale);
    }

    public boolean addEdificio(Edificio edificio) {
        if (!this.isPosizioneOccupata(edificio.getPosizione())) {
            this.edifici.put(edificio.getPosizione(), edificio);
        } 
        return false;
    }

}
