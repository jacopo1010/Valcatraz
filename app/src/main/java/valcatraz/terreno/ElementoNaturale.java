package valcatraz.terreno;

import java.util.ArrayList;
import java.util.List;

import valcatraz.oggetti.Materiale;

public class ElementoNaturale {

    private int vita;
    private final String nome;
    private List<Materiale> materiali;

    public ElementoNaturale(int vita, String nome,List<Materiale> materiali) {
        this.vita = vita;
        this.nome = nome;
        this.materiali = materiali;
    }

    public void subisciDanno(int danno) {
        this.vita -= danno;
        if (this.vita < 0)
            this.vita = 0;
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

    public List<Materiale> getMateriali() {
        return materiali;
    }

    public List<Materiale> rilasciaMateriali() {
        if (this.isDistrutto() == false)
            return new ArrayList<>();
        List<Materiale> copia = new ArrayList<>(this.materiali);
        this.materiali.clear();
        return copia;
    }

}
