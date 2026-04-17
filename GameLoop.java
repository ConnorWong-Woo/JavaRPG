import java.util.Scanner;

public class GameLoop {
    char[][] map = new char[16][16];
    private boolean gameOver = false;

    public GameLoop(Scanner sc) {
        // Game map initialization
        for (int y = 0; y < this.map.length; y++) {
            for (int x = 0; x < this.map.length; x++) {
                this.map[y][x] = '#';
            } 
        }
        // Gameloop
        while (!this.gameOver) {
            int x = sc.nextInt();
            int y = sc.nextInt();
            if (x > this.map.length || y > this.map.length) {
                System.out.println("Out of bounds!");
            } else {
                this.map[y][x] = 'x';
                Util.clear();
                System.out.printf("Map: %dx %dy set to x!", x, y);
                getMap();
            }
        }
        sc.close();

    }

    public void getMap() {
        for (int y = 0; y < this.map.length; y++) {
            for (int x = 0; x < this.map[y].length; x++) {
                System.out.print(this.map[y][x] + " ");
            } 
            System.out.println();
        }
    }
}
