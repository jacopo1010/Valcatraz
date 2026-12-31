package valcatraz.costruzioni;

import java.util.ArrayList;
import java.util.List;

/**
 * 
 * Classe NON appartenente al dominio
 * ma visto che con information expert e per le logiche di gioco
 * che voglio implementare non c'era nessun papabile canditato 
 * a gestire i Proggetti grazie a Pure Fabrication di GRASP
 * ho creato questa classe.
 *  
 * @see Progetto
 * @author  Jacopo Orrù
 */

public class Catalogo {

    private List<Progetto> progettiNelGioco;

    public Catalogo() {
        this.progettiNelGioco = new ArrayList<>();
    }

    private void create(){
        
    }

    public List<Progetto> getProgettiNelGioco() {
        return progettiNelGioco;
    }

    public void setProgettiNelGioco(List<Progetto> progettiNelGioco) {
        this.progettiNelGioco = progettiNelGioco;
    }

    

}
