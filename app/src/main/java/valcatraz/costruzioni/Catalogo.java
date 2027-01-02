package valcatraz.costruzioni;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 *
 * Classe NON appartenente al dominio ma visto che con information expert e per
 * le logiche di gioco che voglio implementare non c'era nessun papabile
 * canditato a gestire i Proggetti grazie a Pure Fabrication di GRASP ho creato
 * questa classe.
 *
 * @see Progetto
 * @author Jacopo Orrù
 */
public class Catalogo {

    private List<Progetto> progettiNelGioco;

    public Catalogo() {
        this.progettiNelGioco = new ArrayList<>();
        this.create();
    }

    private void create() {
        this.progettiNelGioco.add(new Progetto("parete", "una semplice parete di legno",
                Map.of("legno", 1)));
        this.progettiNelGioco.add(new Progetto("porta", "una porta di legno con i cardini di ferro",
                Map.of("legno", 3, "ferro", 1)));
    }

    public List<Progetto> getProgettiNelGioco() {
        return progettiNelGioco;
    }

    public void setProgettiNelGioco(List<Progetto> progettiNelGioco) {
        this.progettiNelGioco = progettiNelGioco;
    }

    public Progetto getProgetto(String nomeProgetto) {
        for (Progetto progetto : progettiNelGioco) {
            if (progetto.getNome().equalsIgnoreCase(nomeProgetto)) {
                return progetto;
            }
        }
        return null;
    }

}
