import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Expedition exp = new Expedition();
        boolean gaming = true;
        Scanner s = new Scanner(System.in);
        while (gaming == true) {
            System.out.println("1- New Game, 2-Quit");
            String choose = s.nextLine().trim();
            if (choose.equals("1")) {
                System.out.println("Welcome to the New Game");
                System.out.println("The purpose of the game is to collect 3 relics and find the exit");
                System.out.println("The meaning of the symbols:");
                System.out.println("@: Player\nS: Start\nX: Exit\nR: Relic\nH: Hazard\nC: Cache");

                int rows = 0;
                while (rows < 5 || rows > 12) {
                    System.out.println("Enter rows (5-12): ");
                    while (!s.hasNextInt()) {
                        System.out.println("Please enter a valid number");
                        s.nextLine();
                    }
                    rows = s.nextInt();
                    s.nextLine();
                    if (rows < 5 || rows > 12) {
                        System.out.println("Please enter a valid number");
                    }
                }

                int columns = 0;
                while (columns < 5 || columns > 12) {
                    System.out.println("Enter columns (5-12): ");
                    while (!s.hasNextInt()) {
                        System.out.println("Please enter a valid number");
                        s.nextLine();
                    }
                    columns = s.nextInt();
                    s.nextLine();
                    if (columns < 5 || columns > 12) {
                        System.out.println("Please enter a valid number");
                    }
                }


                boolean started = exp.startNewGame(rows, columns);
                if (started == false) {
                    System.out.println("Please enter a valid number");
                } else {
                    while (exp.getStatus().equals("ACTIVE")) {
                        System.out.println(exp.renderMap());
                        System.out.println("Energy: " + exp.getEnergy() + "/" + exp.getMaxEnergy());
                        System.out.println("Relics: " + exp.getCollectedRelics() + "/" + exp.getRequiredRelics());
                        System.out.println("Moves: " + exp.getMoves());
                        System.out.println("Choose a direction to move (U/D/L/R): ");
                        String direction = s.nextLine().trim();
                        String result = exp.move(direction);
                        if (result.equals("BLOCKED")) {
                            System.out.println("You cannot move there");
                        } else if (result.equals("INVALID_COMMAND")) {
                            System.out.println("Invalid command");
                        }

                    }
                    System.out.println(exp.renderMap());
                    System.out.println("Game over, status: " + exp.getStatus());
                    System.out.println("Final Score: " + exp.getScore());
                }
            } else if (choose.equals("2")) {
                System.out.println("Successfully Quit");
                gaming = false;
            } else {
                System.out.println("Please enter a correct value");
            }
        }
    }
}
