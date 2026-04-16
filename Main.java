import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        Util.clear();
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to the game! Please enter your name.\n");
        Player p = new Player(sc.next());
        System.out.println(p);

        GameLoop game = new GameLoop();
        game.getMap();
        
        sc.close();
    }
}
