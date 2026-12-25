package valcatraz.personaggi;

import java.util.Objects;
import java.util.UUID;

import valcatraz.inventario.Inventario;

public class Giocatore {

    private final static int VITA = 10;
    private final UUID id;
    private String name;
    private Inventario inventario;
    
    
    public Giocatore(String name) {
        this.name = name;
        this.id = UUID.randomUUID();
        this.inventario = new Inventario();
    }


    public static int getVita() {
        return VITA;
    }


    public String getName() {
        return name;
    }


    public void setName(String name) {
        this.name = name;
    }


    public Inventario getInventario() {
        return inventario;
    }


    public void setInventario(Inventario inventario) {
        this.inventario = inventario;
    }

    
    public UUID getId() {
        return id;
    }    

    @Override
    public String toString() {
        return "Giocatore [name=" + name + ", vita=" + VITA + "]";
    }


    @Override
    public int hashCode(){
        return Objects.hash(this.id);
    }

    @Override 
    public boolean equals(Object obj){
        if(obj == null || this.getClass() != obj.getClass())
            return false;
        Giocatore other = (Giocatore) obj;
        return this.id == other.getId();
    }

    
    

}
