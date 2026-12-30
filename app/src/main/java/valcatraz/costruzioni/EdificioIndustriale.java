package valcatraz.costruzioni;

import java.util.ArrayList;
import java.util.List;

import valcatraz.oggetti.Materiale;
import valcatraz.posizioni.Posizione;

public class EdificioIndustriale extends Edificio {


    public EdificioIndustriale(String nome, String descrizione, int vita ,Posizione posizione, Progetto progetto) {
        super(nome, descrizione, vita, posizione, progetto);
    }


    public List<Materiale> produci(List<Materiale> grezzi){
        return new ArrayList<>();
    }

    

}
