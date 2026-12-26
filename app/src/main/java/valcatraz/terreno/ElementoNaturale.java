package valcatraz.terreno;

public class ElementoNaturale {
   
    private int vita;
    private final String nome;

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


    public String getNome() {
        return nome;
    }


    
}
