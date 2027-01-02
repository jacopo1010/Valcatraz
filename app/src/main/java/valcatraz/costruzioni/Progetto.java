package valcatraz.costruzioni;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import valcatraz.oggetti.Oggetto;

public class Progetto extends Oggetto{

   private final int numeroProgetti;
   private List<ParteDelProgetto> parti;
   private Map<String,Integer> materiali;
   
   
   public Progetto(String nome, String descrizione, int numeroProgetti, Map<String,Integer> materiali) {
    super(nome, descrizione);
    this.numeroProgetti = numeroProgetti;
    this.materiali = materiali;
    this.parti = new ArrayList<>(this.numeroProgetti);
   }


   /**
    * Un progetto è composto da 1 a N parti di progetto.
    * Quindi dovrebbe conoscere quali parti creare
    * N.B: metodo ancora da finire.(ci devo ragionare)
    * 
    * @see ParteDelProgetto
    * @return
    */ 
   private void createPartiDelProgetto(){

   }
   
   

   public List<ParteDelProgetto> getParti() {
    return parti;
   }

   public void setParti(List<ParteDelProgetto> parti) {
    this.parti = parti;
   }

   public Map<String, Integer> getMateriali() {
    return materiali;
   }


   public int getNumeroProgetti() {
      return numeroProgetti;
   }

   


   

}
