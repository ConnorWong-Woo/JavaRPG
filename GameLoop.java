public class GameLoop {
    char[][] map = new char[16][16];

    public GameLoop() {
        for (int y = 0; y < this.map.length; y++) {
            for (int x = 0; x < this.map[y].length; x++) {
                this.map[y][x] = '#';
            } 
        }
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
