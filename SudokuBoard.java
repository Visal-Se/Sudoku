// Visal Se
// CS 143
// HW 1: Sudoku #1 (Board Setup), Core topics: 2D Arrays, reading from a file,
//       creating a class (fields, constructors, toString) +
// HW 2: Sudoku #2, Core topics: sets, maps, efficiency, boolean zen

// This program will: adds two new methods to our board class that will allow us to:
// 1) verify a board follows the rules of Sudoku and 
// 2) check if the board is solved.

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
   // new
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
   
   //new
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
   
   // new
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
   
   // new
   private int[][] miniSquare(int spot) {
      int[][] mini = new int[3][3];
      for(int r = 0; r < 3; r++) {
         for(int c = 0; c < 3; c++) {
            mini[r][c] = board[(spot - 1) / 3 * 3 + r][(spot - 1) % 3 * 3 + c];
         }
      }
      return mini;
   }
   
   // new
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

   // new
   public boolean isValid() {
      return checkData() && checkRows() && checkColumns() && checkSquares(); 
   }
   
   // new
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