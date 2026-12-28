package valcatraz;

import java.time.LocalDateTime;

import valcatraz.personaggi.Giocatore;
import valcatraz.personaggi.Personaggio;
import valcatraz.terreno.Mondo;

public class Partita {

       
    private boolean isFinished;
    private LocalDateTime time;
    private Mondo mondo;
    

    public Partita(){
        this.isFinished = false;
        this.time = LocalDateTime.now();
        this.mondo = new Mondo();
    }


    public boolean giocatoreIsVivo() {
        Giocatore player = this.mondo.getPlayer();
        if(player == null){
            throw new NullPointerException();
        }
        return player.getVita() != 0;
    }

    public boolean isFinished() {
        return isFinished;
    }

    public void setFinished(boolean isFinished) {
        this.isFinished = isFinished;
    }


    public LocalDateTime getTime() {
        return time;
    }


    public void setTime(LocalDateTime time) {
        this.time = time;
    }


    public Mondo getMondo() {
        return mondo;
    }


    public void setMondo(Mondo mondo) {
        this.mondo = mondo;
    }


    


   
    
    


}
