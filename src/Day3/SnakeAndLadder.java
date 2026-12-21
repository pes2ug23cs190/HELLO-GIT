package day3;

public class SnakeAndLadder {
    private static final int WINNING_POSITION = 100;
    private static final int NO_PLAY = 0;
    private static final int LADDER = 1;
    private static final int SNAKE = 2;

    public static void main(String[] args) {
        System.out.println("Welcome to Snake and Ladder Game!");

        int player1Pos = 0;
        int player2Pos = 0;
        int player1Rolls = 0;
        int player2Rolls = 0;

        boolean isPlayer1Turn = true;

        while (player1Pos < WINNING_POSITION && player2Pos < WINNING_POSITION) {
            int die = (int) (Math.random() * 6) + 1;       // 1 to 6
            int option = (int) (Math.random() * 3);        // 0: No Play, 1: Ladder, 2: Snake

            String optionName;
            int newPos;

            if (isPlayer1Turn) {
                player1Rolls++;
                newPos = player1Pos;

                if (option == LADDER) {
                    optionName = "Ladder";
                    if (newPos + die <= WINNING_POSITION) {
                        newPos += die;
                    }
                } else if (option == SNAKE) {
                    optionName = "Snake";
                    newPos -= die;
                    if (newPos < 0) {
                        newPos = 0;
                    }
                } else {
                    optionName = "No Play";
                }

                player1Pos = newPos;
                System.out.println("Player 1 | Die: " + die + " | Option: " + optionName + " | Position: " + player1Pos);

                // Play again on Ladder (unless already won)
                if (option != LADDER && player1Pos < WINNING_POSITION) {
                    isPlayer1Turn = false;
                }
            } else {
                player2Rolls++;
                newPos = player2Pos;

                if (option == LADDER) {
                    optionName = "Ladder";
                    if (newPos + die <= WINNING_POSITION) {
                        newPos += die;
                    }
                } else if (option == SNAKE) {
                    optionName = "Snake";
                    newPos -= die;
                    if (newPos < 0) {
                        newPos = 0;
                    }
                } else {
                    optionName = "No Play";
                }

                player2Pos = newPos;
                System.out.println("Player 2 | Die: " + die + " | Option: " + optionName + " | Position: " + player2Pos);

                // Play again on Ladder (unless already won)
                if (option != LADDER && player2Pos < WINNING_POSITION) {
                    isPlayer1Turn = true;
                }
            }
        }

        System.out.println("\n--- Game Over ---");
        if (player1Pos == WINNING_POSITION) {
            System.out.println("Winner: Player 1!");
        } else {
            System.out.println("Winner: Player 2!");
        }
        System.out.println("Player 1 total dice rolls: " + player1Rolls);
        System.out.println("Player 2 total dice rolls: " + player2Rolls);
    }
}