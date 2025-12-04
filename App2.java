import java.util.*;
import java.io.*;
public class Main {
  public static void main(String[] args) throws IOException {
   Scanner in = new Scanner(new File("src/main/java/data.txt"));
    String line = in.nextLine();
    String[][] grid = new String[140][line.length()];
    String[][] grid2 = new String[140][line.length()];

    for(int i = 0; i<grid.length; ++i){
      for(int j = 0; j<grid[0].length; ++j){
        grid[i][j] = line.substring(j, j+1);
      }
      if(in.hasNext()){
        line = in.nextLine();
      }
      else{
        break;
      }
    }
    int total = 0;

    for(int i = 0; i<grid.length; ++i){
      for(int j = 0; j<grid[0].length; ++j){
        System.out.print(grid[i][j]);
      }
      System.out.println();
    }
    
    
    for (int i = 0; i < grid.length; i++)
      {
        for (int j = 0; j < grid[i].length; j++)
        {
          if(!grid[i][j].equals("@")){
            continue;
          }
          int cnt = 0;
          if (i != 0 && j != 0) // top left
          {
            if (grid[i - 1][j - 1].equals("@"))
            {
              cnt ++;
            }
          }
          if (i != 0) // top middle
          {
            if (grid[i - 1][j].equals("@"))
            {
              cnt ++;
            }
          }
          if (i != 0 && j != grid[i].length - 1) // top right
          {
            if (grid[i - 1][j + 1].equals("@"))
            {
              cnt ++;
            }
          }
          if (j != 0) // middle left
          {
            if (grid[i][j - 1].equals("@"))
            {
              cnt ++;
            }
          }
          if (j != grid[i].length - 1) // middle right
          {
            if (grid[i][j + 1].equals("@"))
            {
              cnt ++;
            }
          }
          if (i !=  grid.length - 1 && j != 0) // bottom left
          {
            if (grid[i + 1][j - 1].equals("@"))
            {
              cnt ++;
            }
          }
          if (i !=  grid.length - 1) // bottom middle
          {
            if (grid[i + 1][j].equals("@"))
            {
              cnt ++;
            }
          }


          if (i !=  grid.length - 1 && j != grid[i].length - 1) // bottom right
          {
            if (grid[i + 1][j + 1].equals("@"))
            {
              cnt ++;
            }
          }

          if(cnt < 4){
            ++total;
            grid2[i][j] = "x";
          }
          else{
            grid2[i][j] = ".";
          }
        } // end of for loop
}
    for(int i = 0; i<grid2.length; ++i){
      for(int j = 0; j<grid2[0].length; ++j){
        System.out.print(grid2[i][j]);
      }
      System.out.println();
    }
    System.out.println(total);
  }
}
