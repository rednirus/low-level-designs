package lld.dev.repo.snakeandfood;

import java.util.Arrays;

public class Board {
  private final int rows;
   private final int cols;
    private char [][] arr;
    public int getRows() {
        return rows;
    }

    public char[][] getArr() {
        return arr;
    }

    public int getCols() {
        return cols;
    }

    public Board(int rows, int cols) {
        this.arr =  new char [rows][cols];
        this.rows = rows;
        this.cols = cols;
        for(char [] row: arr){
            Arrays.fill(row, '.');
        }
    }

    public boolean isValid(Cell cell){
        return cell.getRow() >= 0 && cell.getRow() < rows &&
                cell.getCol() >= 0 && cell.getCol() < cols;
    }

    public void showBoard(){
        for(int i =0; i <rows; i++){
            for(int j =0; j<cols;j++){
                //System.out.print(arr[i][j]);
            }
            //System.out.println();
        }
    }
}
