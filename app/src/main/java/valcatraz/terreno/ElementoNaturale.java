package valcatraz.terreno;

import java.util.ArrayList;
import java.util.List;

import valcatraz.oggetti.Materiale;
import valcatraz.posizioni.Posizione;

public class ElementoNaturale {

    private int vita;
    private final String nome;
    private final Posizione posizione;
    private final Mondo mondo;
    private List<Materiale> materiali;
    

    public ElementoNaturale(int vita, String nome,List<Materiale> materiali,Posizione posizione,Mondo mondo) {
        this.vita = vita;
        this.nome = nome;
        this.posizione = posizione;
        this.mondo = mondo;
        this.materiali = new ArrayList<>(materiali);
    }

    public void subisciDanno(int danno) {
        this.vita -= danno;
        if (this.vita < 0 || this.isDistrutto()){
            this.vita = 0;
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

    public List<Materiale> rilasciaMateriali() {
        if(isDistrutto()){
        List<Materiale> copia = new ArrayList<>(this.materiali);
        this.materiali.clear();
        this.mondo.aggiungiMateriali(copia);
        return copia;
        }
        return new ArrayList<>();
    }

    public Mondo getMondo() {
        return mondo;
    }

    

}
