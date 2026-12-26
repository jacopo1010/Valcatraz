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
    
    public boolean aggiungiElementoNaturale(ElementoNaturale elem){
        /* se la casella nel mondo è libera (non c'è nessun elemento allora lo posiziono) */
         if(this.elementiNaturali.containsKey(elem.getPosizione()) || this.personaggi.containsKey(elem.getPosizione()))
            return false;
        this.elementiNaturali.put(elem.getPosizione(), elem);
        return true;
    }
    
    public ElementoNaturale getElementoNaturale(Posizione posizione){
        return this.elementiNaturali.get(posizione);
    }
    
     public boolean aggiungiPersonaggio(Personaggio personaggio){
        /* se la casella nel mondo è libera (non c'è nessun elemento allora lo posiziono) stesso ragionamento di prima */
         if(this.elementiNaturali.containsKey(personaggio.getPosizione()) || this.personaggi.containsKey(personaggio.getPosizione()))
            return false;
        this.personaggi.put(personaggio.getPosizione(), personaggio);
        return true;
    }
    
    public Personaggio getPersonaggio(Posizione posizione){
        return this.personaggi.get(posizione);
    }
    

}
