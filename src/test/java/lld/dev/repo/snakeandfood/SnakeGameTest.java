package lld.dev.repo.snakeandfood;

import org.junit.jupiter.api.Test;

import java.util.Scanner;

public class SnakeGameTest {

    @Test
    public void test() throws InterruptedException {
        Game game= new Game(10, 10);

        InputHandler inputHandler = new InputHandler(game);

        Scanner scanner = new Scanner(System.in);

        System.out.println("Controls: W=Up, S=Down, A=Left, D=Right, Q=Quit");

        while (game.getGameState() == GameState.RUNNING) {

            System.out.print("Enter move: ");
            String input = scanner.nextLine();

            if ("Q".equalsIgnoreCase(input)) {
                System.out.println("Game Quit!");
                break;
            }

            // Update direction
            inputHandler.handleInput(input);

            // Move snake one step
            game.play();

            System.out.println("Score: " + game.getScore());
        }

        scanner.close();
        System.out.println("Game Over!");

    }
}
