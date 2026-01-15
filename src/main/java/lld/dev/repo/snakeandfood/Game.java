package lld.dev.repo.snakeandfood;

import java.util.Random;

public class Game {
    private Cell start;
    private Snake snake;
    private Food food;
    private GameState gameState;
    private Board board;

    public int getScore() {
        return score;
    }

    private int score;
    private Random random;
    public Game(int rows, int cols) {
        this.start = new Cell(rows/2, cols/2);
        this.snake = new Snake(start, Direction.RIGHT);
        this.gameState = GameState.RUNNING;
        this.board = new Board(rows, cols);
        this.score = 0;
        this.random =  new Random();
        board.getArr()[start.getRow()][start.getCol()]= 'S';
        spwanFood();
    }

    public GameState getGameState() {
        return gameState;
    }

    public void changeDirection(Direction direction){
        this.snake.setDirection(direction);
    }
    public void play(){
        if(gameState != GameState.RUNNING) return ;
        Cell nextCell = snake.nextCell();
        System.out.println("Current cell "+ nextCell);
        if(!board.isValid(nextCell)){
            System.out.println("Game Over,  cell outside board"+ nextCell);
            this.gameState= GameState.OVER;
            return;
        }
        boolean isFood = food.getPosition().equals(nextCell);
        if(!snake.move(nextCell, isFood)){
            System.out.println("Game Over, snake bite itself"+ nextCell);
            this.gameState= GameState.OVER;
            return;
        }
        board.getArr()[nextCell.getRow()][nextCell.getCol()]= 'S';
        if(isFood){
            score++;
            spwanFood();
        }
    }
    private void spwanFood() {
        Cell cell;
        do{
            cell = new Cell(random.nextInt(board.getRows()),
                    random.nextInt(board.getCols()));
        }while (snake.getOccupied().contains(cell));
        board.getArr()[cell.getRow()][cell.getCol()]= 'F';
        this.food = new Food(cell);
    }

    public void showBoard() {
        board.showBoard();
    }
}
