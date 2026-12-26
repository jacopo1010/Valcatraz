package valcatraz.terreno;

import java.math.*;

public class ElementoNaturale {
   
    private int vita;
    private String nome;

    public ElementoNaturale(int vita,String nome) {
        this.vita = vita;
        this.nome = nome;
    }

    public void subisciDanno(int danno) {
       this.vita -= danno;
       if(this.vita < 0)
        this.vita = 0;
    }

    public boolean isDistrutto() {
        return this.vita == 0;
    }

    public int getVita() {
        return vita;
    }

    public void setVita(int vita) {
        this.vita = vita;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    
}
