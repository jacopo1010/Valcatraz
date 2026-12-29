package valcatraz.terreno;

import java.util.ArrayList;
import java.util.List;

import valcatraz.oggetti.Materiale;
import valcatraz.posizioni.Posizione;

public class ElementoNaturale {

    private int vita;
    private final String nome;
    private final Posizione posizione;
    private List<Materiale> materiali;
    

    public ElementoNaturale(int vita, String nome,List<Materiale> materiali,Posizione posizione) {
        this.vita = vita;
        this.nome = nome;
        this.posizione = posizione;
        this.materiali = new ArrayList<>(materiali);
    }

    public void subisciDanno(int danno) {
        this.vita -= danno;
        if (this.vita < 0){
            this.vita = 0;
            this.rilasciaMateriali();
        }
    }

    public boolean isDistrutto() {
        return this.vita == 0;
    }

    public int getVita() {
        return vita;
    }

    public String getNome() {
        return nome;
    }

    public Posizione getPosizione() {
        return posizione;
    }

    private List<Materiale> rilasciaMateriali() {
        if (this.isDistrutto() == false)
            return new ArrayList<>();
        List<Materiale> copia = new ArrayList<>(this.materiali);
        this.materiali.clear();
        return copia;
    }

}
