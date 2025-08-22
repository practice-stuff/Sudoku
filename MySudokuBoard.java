/*
   This is started code for Crystal's Sudoku #2.
   The code is not pretty, but it works.
*/
// Candice Doan
// CS 143
// HW Core Topics: how to create 4 boolean methods & apply them to isValid() & is Solved() in the HW checker file
// 
// This program should let users know if their matrix input is a) all valid characters & b) correct within the rules of sudoku 
// 
import java.util.*;
import java.io.*;
import java.util.HashSet.*;
import java.util.Set.*;

public class MySudokuBoard {
   public final int SIZE = 9;
   protected char[][] myBoard;
   
   public MySudokuBoard(String theFile) {
      myBoard = new char[SIZE][SIZE];
      try {
         Scanner file = new Scanner(new File(theFile));
         for(int row = 0; row < SIZE; row++) {
            String theLine = file.nextLine();
            for(int col = 0; col < theLine.length(); col++) {
               myBoard[row][col] = theLine.charAt(col);
            }
         }
      } catch(Exception e) {
         System.out.println("Something went wrong :(");
         e.printStackTrace();
      }
   }
   
   public String toString() {
      String result = "My Board:\n\n";
      for(int row = 0; row < SIZE; row++) {
         for(int col = 0; col < SIZE; col++) {
            result += (myBoard[row][col]);
         }
         result += ("\n");
      }
      return result;
   }

   public boolean isValid()
   {
      return isBoardFullOfValidCharacters() && areRowsValid() && areColumnsValid();
   }   
   
   public boolean isSolved()
   {
      return isGridValid();
   }
   
   public boolean isBoardFullOfValidCharacters()
   {
      for (int row = 0; row <= 8; row++)
      {
         for (int col = 0; col <=8; col++)
         {
            char datacheck = myBoard[row][col];
//      System.out.println(datacheck);
            if (datacheck != '.')
            { 
               if ( datacheck < '1' || datacheck > '9' )
               {
//                  System.out.println("character invalid:" + datacheck);
                  return false;
               }
            }

          }
      }
      return true;
   }
   public boolean areRowsValid()
   {
      for (int row = 0; row <= 8; row++)
      {
         Set<Character> rowcheck = new HashSet<>();
         for (int col = 0; col <=8; col++)
         {
            char datacheck = myBoard[row][col];
            if (rowcheck.contains(datacheck))
            {
               return false;
            }
            rowcheck.add(datacheck);
          }
       }
       return true;
   }
       
  public boolean areColumnsValid()
   {
      for (int col = 0; col <= 8; col++)
      {
         Set<Character> ccheck = new HashSet<>();
         for (int row = 0; row <=8; row++)
         {
            char datacheck = myBoard[row][col];
            if (ccheck.contains(datacheck))
            {
               return false;
            }
            ccheck.add(datacheck);
          }
       }
       return true;
   }
   
   private int[][] miniSquare(int spot) {
      int [][] mini = new int [3][3];
      for(int r = 0; r < 3; r++) {
         for(int c = 0; c < 3; c++) {
            // whoa - wild! This took me a solid hour to figure out (at least)
            // This translates between the "spot" in the 9x9 Sudoku board
            // and a new mini square of 3x3
            mini[r][c] = myBoard[(spot - 1) / 3 * 3 + r][(spot - 1) % 3 * 3 + c];
         }
      }
      return mini;
   }

   public boolean isGridValid()
   {
      List<Integer> list = new ArrayList<>();
      Set<Integer> matrixValues = new HashSet<>();
      int [][] empty = new int [3][3];
            
      for (int i = 1; i <= 9; i++)
      {
         empty = miniSquare(i);
         list = new ArrayList<>();
         matrixValues = new HashSet<>();
         for (int r = 0; r<= 2; r++)
         {
            for (int j = 0; j <= 2; j++)
            {
            list.add(empty[r][j]);
            }
         }            
         for (Integer input: list)
         {
            if (!matrixValues.add(input));
            {
            return false;
            }
   }         
}
return true;
}   
}
 /*
JGrasp output below:
Checking empty board...failed.
 Checking incomplete, valid board...failed.
 Checking complete, valid board...failed.
 Checking dirty data board...passed.
 Checking row violating board...passed.
 Checking col violating board...passed.
 Checking row&col violating board...passed.
 Checking mini-square violating board...passed.
 /*     
