package lld.dev.repo.snakeandfood;

public class InputHandler {

    private final Game game;

    public InputHandler(Game game) {
        this.game = game;
    }

    public void handleInput(String input) {
        if (input == null || input.isEmpty()) return;

        switch (input.toUpperCase().charAt(0)) {
            case 'W' : {game.changeDirection(Direction.UP); break;}
            case 'S' : {game.changeDirection(Direction.DOWN);break;}
            case 'A' : {game.changeDirection(Direction.LEFT);break;}
            case 'D' : {game.changeDirection(Direction.RIGHT);break;}
        }
    }
}

