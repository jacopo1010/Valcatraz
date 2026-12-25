package valcatraz.personaggi;

import java.util.UUID;

public abstract class Personaggio {

    private final UUID id;
    private String name;
    private int vita;
   
    public Personaggio(String name,int vita) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.vita = vita;
    }

    protected abstract void mena();

    protected abstract void sposta();

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public int getVita() {
        return vita;
    }


    public void setVita(int vita) {
        this.vita = vita;
    }
    
    

    
    
}
