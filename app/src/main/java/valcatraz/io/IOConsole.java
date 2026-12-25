package valcatraz.io;

import java.util.Scanner;

public class IOConsole implements IO{

    private Scanner scanner;

    public IOConsole(){
        this.scanner = new Scanner(System.in);
    }

    @Override
    public void stampaMessaggio(String msg) {
        System.out.println(msg);
    }

    @Override
    public String getInput() {
        String stampa = scanner.nextLine();
        return stampa;
    }

}
