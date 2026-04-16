public class Player {
    String name;
    int health;
    int[] pos;

    public Player(String n) {
        this.name = n;
        this.health = 100;
        this.pos = new int[2];
        pos[0] = 0;
        pos[1] = 0;
    }

    public String toString() {
        Util.clear();
        return String.format("Player Information:\nName: %s\nHealth: %d\nPos: (%s, %s)",
        this.name, this.health, this.pos[0], this.pos[1]);
    }
}
