import java.util.Random;

public class Expedition {

    private char[][] map;
    private String status;
    private int row;
    private int column;
    private int energy;
    private int maxEnergy;
    private int requiredRelics;
    private int collectedRelics;
    private int moves;

    public Expedition() {
        status = "NOT_STARTED";
        map = new char[0][0];
        row = -1;
        column = -1;
        energy = 0;
        maxEnergy = 0;
        requiredRelics = 0;
        collectedRelics = 0;
        moves = 0;
    }

    public boolean startNewGame(int rows, int cols) {
        if (rows < 5 || rows > 12) {
            return false;
        }
        if (cols < 5 || cols > 12) {
            return false;
        }
        map = new char[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                map[i][j] = '.';
            }
        }
        map[0][0] = 'S';
        Random r = new Random(System.currentTimeMillis());

        int full = 0;
        while (full < 1) {
            int ro = r.nextInt(rows);
            int col = r.nextInt(cols);
            if (map[ro][col] == '.') {
                map[ro][col] = 'X';
                full++;
            }
        }
        int numofcache = 0;
        while (numofcache < 1) {
            int ro = r.nextInt(rows);
            int col = r.nextInt(cols);
            if (map[ro][col] == '.') {
                map[ro][col] = 'C';
                numofcache++;
            }
        }

        int numofrelic = 0;
        while (numofrelic < 3) {
            int ro = r.nextInt(rows);
            int col = r.nextInt(cols);
            if (map[ro][col] == '.') {
                map[ro][col] = 'R';
                numofrelic++;
            }
        }

        int numofhazard = 0;
        while (numofhazard < 3) {
            int ro = r.nextInt(rows);
            int col = r.nextInt(cols);
            if (map[ro][col] == '.') {
                map[ro][col] = 'H';
                numofhazard++;
            }
        }
        status = "ACTIVE";
        row = 0;
        column = 0;
        maxEnergy = 4 * rows * cols;
        energy = maxEnergy;
        requiredRelics = 3;
        collectedRelics = 0;
        moves = 0;

        return true;
    }

    public String renderMap() {
        if (status.equals("NOT_STARTED")) {
            return "";
        }
        String result = "";
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[0].length; j++) {
                if (i == row && j == column) {
                    result += "@";
                } else {
                    result += map[i][j];
                }
                if (j < map[0].length - 1) {
                    result += " ";
                }
            }
            if (i < map.length - 1) {
                result += "\n";
            }
        }
        return result;
    }

    public String move(String direction) {
        if (!status.equals("ACTIVE")) {
            return "NOT_ACTIVE";
        }
        if (direction == null || (!direction.equals("R") && !direction.equals("U") && !direction.equals("L") && !direction.equals("D"))) {
            return "INVALID_COMMAND";
        }
        int newrow = row;
        int newcolumn = column;
        if (direction.equals("U")) {
            newrow--;
        }
        if (direction.equals("D")) {
            newrow++;
        }
        if (direction.equals("L")) {
            newcolumn--;
        }
        if (direction.equals("R")) {
            newcolumn++;
        }
        if (newrow < 0 || newrow >= map.length || newcolumn < 0 || newcolumn >= map[0].length) {
            return "BLOCKED";
        }
        row = newrow;
        column = newcolumn;
        moves++;
        energy--;
        if (energy<=0){
            energy=0;
            status="DEFEAT";
            return "DEFEAT";
        }
        if (map[row][column]=='R'){
            collectedRelics++;
            map[row][column]='.';
        }
        if (map[row][column]=='H'){
            energy-=2;
            if (energy<0){
                energy=0;
            }
        }
        if (map[row][column]=='C') {
            energy += 5;
            if (energy > maxEnergy) {
                energy = maxEnergy;
            }
            map[row][column]='.';
        }
        if (energy==0){
            status="DEFEAT";
            return "DEFEAT";
        }
        if (map[row][column]=='X') {
            if (collectedRelics==requiredRelics){
                status="VICTORY";
                return "VICTORY";
            }
            else{
                status="ABANDONED";
                return "ABANDONED";
            }
        }
        return "MOVED";
    }

    public char[][] getMap() {
        char[][] copy = new char[map.length][];
        for (int i = 0; i < map.length; i++) {
            copy[i] = new char[map[i].length];
            for (int j = 0; j < map[i].length; j++) {
                copy[i][j] = map[i][j];
            }
        }
        return copy;
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public int getEnergy() {
        return energy;
    }

    public int getMaxEnergy() {
        return maxEnergy;
    }

    public int getCollectedRelics() {
        return collectedRelics;
    }

    public int getRequiredRelics() {
        return requiredRelics;
    }

    public int getMoves() {
        return moves;
    }

    public String getStatus() {
        return status;
    }

    public int getScore() {
        if (status.equals("NOT_STARTED")) {
            return 0;
        } else {
            return 100 * collectedRelics + 5 * energy;
        }
    }


}
