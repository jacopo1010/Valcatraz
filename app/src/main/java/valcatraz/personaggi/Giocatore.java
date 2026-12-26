package valcatraz.personaggi;

import java.util.Objects;

import valcatraz.inventario.Inventario;
import valcatraz.posizioni.Direzione;
import valcatraz.posizioni.Posizione;

public class Giocatore extends Personaggio{

    private final static int VITA = 10;
    private Inventario inventario;
    
    public Giocatore(String name,Posizione posizione) {
        super(name,VITA,posizione);
        this.inventario = new Inventario();
    }    


    @Override
    protected void mena() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'mena'");
    }

    @Override
    protected void sposta(Direzione direzione) {
        if(direzione != null){
             Posizione nuova = this.getPosizione().creaNuovaPosizioneSpostata(direzione);
             this.setPosizione(nuova);
        }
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
