package lld.dev.repo.snakeandfood;

import java.util.*;

public class Snake {
    private final Deque<Cell> body;
    private final Set<Cell> occupied;
    private Direction direction;

    public Deque<Cell> getBody() {
        return body;
    }

    public Set<Cell> getOccupied() {
        return Collections.unmodifiableSet(occupied);
    }

    public Snake(Cell start, Direction direction) {
        this.body = new ArrayDeque<>();
        this.occupied = new HashSet<>();
        this.direction = direction;
        this.body.addFirst(start);
        this.occupied.add(start);
    }

    public boolean isOpposite(Direction newDir) {
        return (direction == Direction.UP && newDir == Direction.DOWN)
                || (direction == Direction.DOWN && newDir == Direction.UP)
                || (direction == Direction.LEFT && newDir == Direction.RIGHT)
                || (direction == Direction.RIGHT && newDir == Direction.LEFT);
    }

    public void setDirection(Direction newDirection) {
        if (!isOpposite(newDirection)) {
            this.direction = newDirection;
        }
    }

    public Cell getHead() {
        return body.getFirst();
    }
    public boolean move(Cell  cell, boolean grow){
        if(occupied.contains(cell)) return false;
        body.addFirst(cell);
        occupied.add(cell);
        if(!grow){
            Cell removed = body.removeLast();
            occupied.remove(removed);
        }
        return true;
    }

    public Cell nextCell(){
        Cell head = getHead();
        switch (direction){
            case UP : {
                return new Cell(head.getRow()-1, head.getCol());
            }
            case DOWN : {
                return new Cell(head.getRow()+1, head.getCol());
            }
            case LEFT : {
                return new Cell(head.getRow(), head.getCol()-1);
            }
            case RIGHT : {
                return new Cell(head.getRow(), head.getCol()+1);
            }
        }
        return null;
    }
}
