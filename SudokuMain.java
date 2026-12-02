// Visal Se
// CS 143
// HW 1: Sudoku #1 (Board Setup), Core topics: 2D Arrays, reading from a file,
// creating a class (fields, constructors, toString)

// This program will: defines a SudokuBoard class that loads a 9x9 Sudoku puzzle
// from a .sdk file into a 2D array and formats it as a readable grid.

import java.io.FileNotFoundException;

// main method:
class SudokuMain {
   public static void main(String[] args) throws FileNotFoundException {
      SudokuBoard board = new SudokuBoard("data1.sdk");
      
      System.out.println(board);
   
   }

}

/*
  ----jGRASP exec: java SudokuMain
 +-------+-------+-------+
 | 2 . . | 1 . 5 | . . 3 |
 | . 5 4 | . . . | 7 1 . |
 | . 1 . | 2 . 3 | . 8 . |
 +-------+-------+-------+
 | 6 . 2 | 8 . 7 | 3 . 4 |
 | . . . | . . . | . . . |
 | 1 . 5 | 3 . 9 | 8 . 6 |
 +-------+-------+-------+
 | . 2 . | 7 . 1 | . 6 . |
 | . 8 1 | . . . | 2 4 . |
 | 7 . . | 4 . 2 | . . 1 |
 +-------+-------+-------+
 
 
  ----jGRASP: Operation complete.
*/