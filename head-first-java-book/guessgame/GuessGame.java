package guessgame;

public class GuessGame {
    Player p1;
    Player p2;
    Player p3;
    public void startGame() {
        p1 = new Player();
        p2 = new Player();
        p3 = new Player();

        int targetNumber = (int) (Math.random() * 10);
        System.out.println("I chose the number " + targetNumber);

        while(true) {
            System.out.print("Player 1: ");
            p1.guess();
            System.out.print("Player 2: ");
            p2.guess();
            System.out.print("Player 3: ");
            p3.guess();

            int guess1 = p1.number;
            int guess2 = p2.number;
            int guess3 = p3.number;

            if (guess1 == targetNumber || guess2 == targetNumber || guess3 == targetNumber) {
                System.out.println("Someone guessed the number!");
                if (guess1 == targetNumber) {
                    System.out.println("Player 1 won the game!");
                }
                if (guess2 == targetNumber) {
                    System.out.println("Player 2 won the game!");
                }
                if (guess3 == targetNumber) {
                    System.out.println("Player 3 won the game!");
                }
                break;
            } else {
                System.out.println("No winners... Try again.");
            }
        }
    }
}
