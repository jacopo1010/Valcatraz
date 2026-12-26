package valcatraz.personaggi;

import java.util.Objects;

import valcatraz.inventario.Inventario;
import valcatraz.posizioni.Posizione;
import valcatraz.terreno.Mondo;

public class Giocatore extends Personaggio{

    private final static int VITA = 10;
    private Inventario inventario;
    
    public Giocatore(String name,Posizione posizione,Mondo mondo) {
        super(name,VITA,posizione,mondo);
        this.inventario = new Inventario();
    }    


    @Override
    public void mena() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'mena'");
    }

    public Inventario getInventario() {
        return inventario;
    }


    public void setInventario(Inventario inventario) {
        this.inventario = inventario;
    }
 

    @Override
    public String toString() {
        return "Giocatore [name=" + this.getName() + ", vita=" + VITA + "]";
    }


    @Override
    public int hashCode(){
        return Objects.hash(this.getId());
    }

    @Override 
    public boolean equals(Object obj){
        if(obj == null || this.getClass() != obj.getClass())
            return false;
        Giocatore other = (Giocatore) obj;
        return this.getId().equals(other.getId());
    }

   


    

    
    

}
