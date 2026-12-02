// Visal Se
// CS 143
// HW 1: Sudoku #1 (Board Setup), Core topics: 2D Arrays, reading from a file,
// creating a class (fields, constructors, toString)

// This program will: defines a SudokuBoard class that loads a 9x9 Sudoku puzzle
// from a .sdk file into a 2D array and formats it as a readable grid.

import java.io.*;
import java.util.*;

public class SudokuBoard {
   private char[][] board;
      
   // pre: fileName is a valid path to a well-formed .sdk file containing 
   // 9 rows of 9 characters (digits '1'-'9' or '.'), otherwise throws 
   // a FileNotFoundException.
   // post: initializes the 9x9 board 2D array and populates it with the 
   // characters read from the specified file.
   public SudokuBoard(String fileName) throws FileNotFoundException {
      board = new char[9][9];
      Scanner input = new Scanner(new File(fileName));
      
      for (int r = 0; r < board.length; r++) {
         String line = input.nextLine();
         
         for (int c = 0; c < board[r].length; c++) {
            char value = line.charAt(c);
            
            if (value == '.') {
               board[r][c] = '.';
            } else {
               board[r][c] = value;
            }
         }
      }
      
      input.close();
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