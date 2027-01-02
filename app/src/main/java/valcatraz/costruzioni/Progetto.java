package valcatraz.costruzioni;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Progetto {

   private final String nome;
   private final String descrizione;
   private List<ParteDelProgetto> parti;
   private Map<String,Integer> materiali;
   
   
   public Progetto(String nome, String descrizione, Map<String,Integer> materiali) {
    this.nome = nome;
    this.descrizione = descrizione;
    this.materiali = materiali;
    this.parti = new ArrayList<>();
   }

   public String getNome() {
    return nome;
   }

   public String getDescrizione() {
    return descrizione;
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

   public void setMateriali(Map<String,Integer> materiali) {
    this.materiali = materiali;
   }


   

}
