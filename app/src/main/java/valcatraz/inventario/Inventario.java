package valcatraz.inventario;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import valcatraz.costruzioni.Progetto;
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
        return Collections.unmodifiableList(this.oggetti);
    }

    public boolean aggiungiOggetto(Oggetto oggetto) {
        if (this.oggetti.size() < NUM_MAX_OGGETTI) {
            return this.oggetti.add(oggetto);
        }
        return false;
    }

    public boolean aggiungiOggetti(List<Oggetto> oggetti) {
        if (this.oggetti.size() + oggetti.size() > NUM_MAX_OGGETTI)
            return false;
        return this.oggetti.addAll(oggetti);
    }

    public boolean removeOggetto(Oggetto oggetto) {
        return this.oggetti.remove(oggetto);
    }

    public Progetto getProgetto(Progetto progetto) {
        for (Oggetto oggetto : oggetti) {
            if (oggetto instanceof Progetto && oggetto.equals(progetto)) {
                return (Progetto) oggetto;
            }
        }
        return null;
    }

}
