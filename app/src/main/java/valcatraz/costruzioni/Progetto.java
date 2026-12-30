package valcatraz.costruzioni;

import java.util.ArrayList;
import java.util.List;

import valcatraz.oggetti.Materiale;

public class Progetto {

   private final String nome;
   private final String descrizione;
   private List<ParteDelProgetto> parti;
   private List<Materiale> materiali;
   
   
   public Progetto(String nome, String descrizione, List<Materiale> materiali) {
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

   public List<Materiale> getMateriali() {
    return materiali;
   }

   public void setMateriali(List<Materiale> materiali) {
    this.materiali = materiali;
   }


   

}
