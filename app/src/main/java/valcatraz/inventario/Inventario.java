package valcatraz.inventario;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import valcatraz.oggetti.Oggetto;

public class Inventario {

    private static final int NUM_MAX_OGGETTI = 50;
    private List<Oggetto> oggetti;
  
    public Inventario() {
        this.oggetti = new ArrayList<>(NUM_MAX_OGGETTI);
    }

    public static int getNumMaxOggetti() {
        return NUM_MAX_OGGETTI;
    }

    public List<Oggetto> getOggetti() {
        return Collections.unmodifiableList(this.getOggetti());
    }
    
    public boolean aggiungiOggetto(Oggetto oggetto){
        if (this.oggetti.size() < NUM_MAX_OGGETTI) {
            return this.oggetti.add(oggetto);
        }
        return false;
    }
    

}
