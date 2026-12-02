import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

class Food {
    private int row;
    private int column;
    private boolean eaten;

    public Food(int row, int column) {
        this.row = row;
        this.column = column;
        this.eaten = false;
    }

    public int getRow() { return row; }
    public void setRow(int row) { this.row = row; }
    public int getColumn() { return column; }
    public void setColumn(int column) { this.column = column; }
    public boolean isEaten() { return eaten; }
    public void setEaten(boolean eaten) { this.eaten = eaten; }
}

class Pacman {
    private int row;
    private int column;
    private int score;

    public Pacman(int row, int column) {
        this.row = row;
        this.column = column;
        this.score = 0;
    }

    public int getRow() { return row; }
    public void setRow(int row) { this.row = row; }
    public int getColumn() { return column; }
    public void setColumn(int column) { this.column = column; }
    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }

    public void move(int dRow, int dColumn) {
        this.row = this.row + dRow;
        this.column = this.column + dColumn;
    }

    public void addScore(int points) {
        this.score = this.score + points;
    }
}

class Ghost {
    private int row;
    private int column;

    public Ghost(int row, int column) {
        this.row = row;
        this.column = column;
    }

    public int getRow() { return row; }
    public void setRow(int row) { this.row = row; }
    public int getColumn() { return column; }
    public void setColumn(int column) { this.column = column; }

    public void move(int dRow, int dColumn) {
        this.row = this.row + dRow;
        this.column = this.column + dColumn;
    }
}

class GameBoard {
    private char[][] grid;
    private ArrayList<Food> foods = new ArrayList<>();

    public GameBoard(String[] layout) {
        grid = new char[layout.length][layout[0].length()];
        for (int r = 0; r < layout.length; r++) {
            for (int c = 0; c < layout[r].length(); c++) {
                char ch = layout[r].charAt(c);
                if (ch == '#') {
                    grid[r][c] = '#';
                } else if (ch == '.') {
                    grid[r][c] = ' ';
                    foods.add(new Food(r, c));   
                } else {
                    grid[r][c] = ' ';
                }
            }
        }
    }

    public boolean isWall(int row, int column) {
        return grid[row][column] == '#';
    }

    public boolean eatFoodAt(int row, int column) {
        for (Food f : foods) {
            if (f.getRow() == row && f.getColumn() == column && !f.isEaten()) {
                f.setEaten(true);
                return true;
            }
        }
        return false;
    }

    public int foodLeft() {
        int count = 0;
        for (Food f : foods) {
            if (!f.isEaten()) {
                count++;
            }
        }
        return count;
    }

    private boolean hasFoodAt(int row, int column) {
        for (Food f : foods) {
            if (f.getRow() == row && f.getColumn() == column && !f.isEaten()) {
                return true;
            }
        }
        return false;
    }

    public void display(Pacman p, Ghost g) {
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[r].length; c++) {
                if (p.getRow() == r && p.getColumn() == c) {
                    System.out.print('P');
                } else if (g.getRow() == r && g.getColumn() == c) {
                    System.out.print('G');
                } else if (grid[r][c] == '#') {
                    System.out.print('#');
                } else if (hasFoodAt(r, c)) {
                    System.out.print('.');
                } else {
                    System.out.print(' ');
                }
            }
            System.out.println();
        }
    }
}

public class Main {
    private GameBoard board;
    private Pacman pacman;
    private Ghost ghost;
    private String state;

    public Main() {
        String[] layout = {
                "#############################",
                "##..........#...#.......... #",
                "#.####.####.#.#.#.####.####.#",
                "#...........................#",
                "#.####.#.#########.#.####.###",
                "#......#.....#.#.....#......#",
                "#.####.#.#########.#.####...#",
                "#...........................#",
                "#.####.####.#.#.#.####.####.#",
                "#...........#...#...........#",
                "#.####.####.#.#.#.####.####.#",
                "#...........................#",
                "#############################"
        };
        board = new GameBoard(layout);
        pacman = new Pacman(11, 14);
        ghost = new Ghost(1, 1);
        state = "running";
    }

    public void play() {
        Scanner sc = new Scanner(System.in);

        while (state.equals("running")) {
            board.display(pacman, ghost);
            System.out.println("Score: " + pacman.getScore() + "   State: " + state);
            System.out.print("Move (W/A/S/D, Q to quit): ");
            String key = sc.next().toUpperCase();

            if (key.equals("Q")) {
                state = "quit";
                continue;
            }

            int dRow = 0;
            int dColumn = 0;
            if (key.equals("W")) { dRow = -1; }
            else if (key.equals("S")) { dRow = 1; }
            else if (key.equals("A")) { dColumn = -1; }
            else if (key.equals("D")) { dColumn = 1; }
            else {
                System.out.println("Use W, A, S, D or Q");
                continue;
            }

            int newRow = pacman.getRow() + dRow;
            int newColumn = pacman.getColumn() + dColumn;

            if (!board.isWall(newRow, newColumn)) {
                pacman.move(dRow, dColumn);
                if (board.eatFoodAt(pacman.getRow(), pacman.getColumn())) {
                    pacman.addScore(10);
                }
            }

            moveGhost();

            if (ghost.getRow() == pacman.getRow() && ghost.getColumn() == pacman.getColumn()) {
                state = "game over";
            } else if (board.foodLeft() == 0) {
                state = "won";
            }
        }

        board.display(pacman, ghost);
        System.out.println("Score: " + pacman.getScore() + "   State: " + state);
    }

    private void moveGhost() {
        Random rand = new Random();
        int[] dRows = {-1, 1, 0, 0};
        int[] dCols = {0, 0, -1, 1};
        int pick = rand.nextInt(4);
        int newRow = ghost.getRow() + dRows[pick];
        int newCol = ghost.getColumn() + dCols[pick];
        if (!board.isWall(newRow, newCol)) {
            ghost.move(dRows[pick], dCols[pick]);
        }
    }

    public static void main(String[] args) {
        Main game = new Main();
        game.play();
    }
}