// Visal Se
// CS 143
// HW 1: Sudoku #1 (Board Setup), Core topics: 2D Arrays, reading from a file,
//       creating a class (fields, constructors, toString) +
// HW 2: Sudoku #2, Core topics: sets, maps, efficiency, boolean zen
// HW 3: Sudoku #3, Core topics: Recursive backtracking

// This program will: add a new method to our board class called "solve()" which will 
// allow us to use recursive backtracking to solve a Sudoku puzzle.

import java.io.*;
import java.util.*;

public class SudokuBoard {
   private int[][] board;
      
   // pre: fileName is a valid path to a well-formed .sdk file containing 
   // 9 rows of 9 characters (digits '1'-'9' or '0'), otherwise throws 
   // a FileNotFoundException.
   // post: initializes the 9x9 board 2D array and populates it with the 
   // characters read from the specified file.
   public SudokuBoard(String fileName) throws FileNotFoundException {
      board = new int[9][9];
      Scanner input = new Scanner(new File(fileName));
      
      for (int r = 0; r < board.length; r++) {
         String line = input.nextLine();
         
         for (int c = 0; c < board[r].length; c++) {
            char value = line.charAt(c);
            
            if (value == '.') {
               board[r][c] = 0;
            } else {
               board[r][c] = value - '0';
            }
         }
      }
      
      input.close();
   }
   
   // pre: none
   // post: returns true if every board value is between 0 and 9 inclusive
   // otherwise, returns false. The board remains unchanged.
   public boolean checkData() {
      for (int r = 0; r < 9; r++) {
         for (int c = 0; c < 9; c++) {
            int val = board[r][c];
            if (val < 0 || val > 9) {
               return false; 
            }
         }
      }
      
      return true; 
   }
   
   // pre: none
   // post: returns true if no row contains duplicate nonzero values
   // otherwise, returns false. The board remains unchanged
   public boolean checkRows() {
      for (int r = 0; r < 9; r++) {
         Set<Integer> number = new HashSet<>();
         for (int c = 0; c < 9; c++) {
            int val = board[r][c];
            if (val != 0) {
               if (!number.add(val)) {
                  return false;
               }
            }
         }
      }
      return true;
   }
   
   // pre: none
   // post: returns true if no column contains duplicate nonzero values
   // otherwise, returns false. The board remains unchanged.
   public boolean checkColumns() {
      for (int c = 0; c < 9; c++) {
         Set<Integer> number = new HashSet<>();
         for (int r = 0; r < 9; r++) {
            int val = board[r][c];
            if (val != 0) {
               if (!number.add(val)) {
                  return false;
               }
            }
         }
      }
      return true;
   }
   
   // pre: the 9x9 board array has been initialized and spot is between 1 and 9
   // post: returns a new 3x3 array containing the values of the specified
   // sub-grid, numbered left to right and top to bottom.
   // The original board remains unchanged.
   private int[][] miniSquare(int spot) {
      int[][] mini = new int[3][3];
      for(int r = 0; r < 3; r++) {
         for(int c = 0; c < 3; c++) {
            mini[r][c] = board[(spot - 1) / 3 * 3 + r][(spot - 1) % 3 * 3 + c];
         }
      }
      return mini;
   }
   
   // pre: none
   // post: returns true if no 3x3 sub-grid contains duplicate nonzero values
   // otherwise, returns false. The board remains unchanged.
   public boolean checkSquares() {
      for (int spot = 1; spot <= 9; spot++) {
         int[][] mini = miniSquare(spot);
         Set<Integer> seen = new HashSet<>();
         for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
               int val = mini[r][c];
               if (val != 0) {
                  if (!seen.add(val)) {
                     return false; 
                  }
               }
            }
         }
      }
      return true;
   }

   // pre: none
   // post: returns true if every value is between 0 and 9 inclusive and no
   // row, column, or 3x3 sub-grid contains duplicate nonzero values
   // otherwise, returns false. The board remains unchanged.
   public boolean isValid() {
      return checkData() && checkRows() && checkColumns() && checkSquares(); 
   }
   
   // pre: none
   // post: returns true if the board is valid and every cell is filled
   // with a number from 1 to 9; otherwise, returns false. The board remains unchanged.
   public boolean isSolved() {
      if (!isValid()) {
         return false;
      }   
      Map<Integer, Integer> counts = new HashMap<>();
      
      for (int r = 0; r < 9; r++) {
         for (int c = 0; c < 9; c++) {
            int val = board[r][c];
            
            if (val >= 1 && val <= 9) {
                counts.put(val, counts.getOrDefault(val, 0) + 1);
            }
         }
      }

      for (int i = 1; i <= 9; i++) {
         if (!counts.containsKey(i) || counts.get(i) != 9) {
            return false;
         }
      }
      return true;
   }
   
   // pre: the 9x9 board array has been initialized
   // post: returns true and complete the board if a solution exists
   // otherwise, returns false and leaves the original board unchanged.
   public boolean solve() {
      if (!isValid()) {
         return false;
      }
      if (isSolved()) {
         return true;
      }
      
      for (int r = 0; r < board.length; r++) {
         for (int c = 0; c < board[r].length; c++) {
            if (board[r][c] == 0) {
               for (int num = 1; num <= 9; num++) {
                  board[r][c] = num;
                  if (solve()) {
                     return true;
                  }
                  board[r][c] = 0;
               }
               return false;
            }
         }
      }
      
      return false;
   }
   
   // pre: the 9x9 board array has been initialized.
   // post: returns a formatted String representation of the 9x9 Sudoku board
   // with borders dividing the 3x3 sub-grids, without modifying the board.
   @Override
   public String toString() {
      String result = "";
   
      for (int r = 0; r < board.length; r++) {
         if (r % 3 == 0) {
            result += "+-------+-------+-------+\n";
         }
   
         for (int c = 0; c < board[r].length; c++) {
            if (c % 3 == 0) {
                result += "| ";
            }   
            
            result += board[r][c] + " ";
         }
   
         result += "|\n";
      }
   
      result += "+-------+-------+-------+\n";
   
      return result;
   }
}