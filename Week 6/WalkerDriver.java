import java.util.Random;
import java.util.Scanner;

class Grid {
    private int[][] obstacles;

    public Grid(int[][] obstacles) {
        this.obstacles = obstacles;
    }

    public boolean isObstacle(int x, int y) {
        for (int[] o : obstacles) {
            if (o[0] == x && o[1] == y) {
                return true;
            }
        }
        return false;
    }
}

class DirectedWalker {
    private int x;
    private int y;
    private Grid grid;

    public DirectedWalker(Grid grid) {
        this.grid = grid;
        this.x = 0;
        this.y = 0;
    }

    public void move(char dir) {
        int nx = x;
        int ny = y;
        if (dir == '^') {
            ny++;
        } else if (dir == 'v') {
            ny--;
        } else if (dir == '<') {
            nx--;
        } else if (dir == '>') {
            nx++;
        } else {
            System.out.println("Invalid direction, use ^ v < >");
            return;
        }
        if (grid.isObstacle(nx, ny)) {
            System.out.println("Ali encounters hurdle at ["
                    + nx + ":" + ny + "]");
            return;
        }
        x = nx;
        y = ny;
    }

    public String toString() {
        return "Ali is at = " + x + " : " + y;
    }
}

class RandomWalker {
    private int x;
    private int y;
    private Grid grid;
    private Random rand;

    public RandomWalker(Grid grid) {
        this.grid = grid;
        this.x = 0;
        this.y = 0;
        this.rand = new Random();
    }

    public void move() {
        int nx = x;
        int ny = y;
        int d = rand.nextInt(4);
        if (d == 0) {
            ny++;
        } else if (d == 1) {
            ny--;
        } else if (d == 2) {
            nx--;
        } else {
            nx++;
        }
        if (grid.isObstacle(nx, ny)) {
            System.out.println("Hasan encounters hurdle at ["
                    + nx + ":" + ny + "]");
            return;
        }
        x = nx;
        y = ny;
    }

    public String toString() {
        return "Hasan is at = " + x + " : " + y;
    }
}

public class WalkerDriver {
    public static void main(String[] args) {
        Grid grid = new Grid(new int[][] { {1, 0}, {0, 2}, {-1, -1}, {2, 2} });
        DirectedWalker ali = new DirectedWalker(grid);
        RandomWalker hasan = new RandomWalker(grid);
        Scanner sc = new Scanner(System.in);

        System.out.println("Starting: Ali's Location is = 0 : 0 "
                + "Hassan's Location is = 0 : 0");
        System.out.println("Hasan has Random Movement, Ali follows order");

        while (true) {
            System.out.print("ALi: Where should i go now: ");
            String line = sc.nextLine().trim();
            if (line.equals("q")) {
                break;
            }
            if (line.length() != 1) {
                System.out.println("Invalid direction, use ^ v < >");
                continue;
            }
            ali.move(line.charAt(0));
            System.out.println(ali);
            hasan.move();
            System.out.println(hasan);
        }
        sc.close();
    }
}
