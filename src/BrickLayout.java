import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class BrickLayout {

    private ArrayList<Brick> bricks;
    private int[][] grid;

    public BrickLayout(String inputFile) {
        ArrayList<String> fileData = getFileData(inputFile);
        ArrayList<Brick> bricks = new ArrayList<Brick>();
        for (String line : fileData) {
            String[] points = line.split(",");
            int start = Integer.parseInt(points[0]);
            int end = Integer.parseInt(points[1]);
            Brick b = new Brick(start, end);
            bricks.add(b);
        }
        grid = new int[30][40];
    }

    public int[][] getGrid() {
        return grid;
    }

    public void dropOneBrick(int place)
    {
        int longestbrick = 0;
        int col = 0;
        for (int i = 0; i < bricks.size(); i++)
        {


            if (bricks.get(i).getEnd() > longestbrick)
            {
                longestbrick = bricks.get(i).getEnd();
            }
        }  int row = bricks.size();
        col = longestbrick;


        int[][] grid = new int[row][col];
        int start = bricks.get(place).getStart() - 1;
        int end = bricks.get(place).getEnd() - 1;
        int tempMax = 0;


        for (int j = start; j <= end; j++)
    {
        int heightHere = 0;
        for (int k = 0; k < row; k++)
        {

            if (grid[k][j] == 1)
            {
                heightHere++;
            }
        }
        if (heightHere > tempMax)
        {
            tempMax = heightHere; //
        }
    }
        int currnyHeight = tempMax + 1;
        int tempy = row - currnyHeight;

        for (int j = start; j <= end; j++)
        {
            grid[tempy][j] = 1;
        }

    }



    public  ArrayList<String> getFileData(String fileName) {
        File f = new File(fileName);
        Scanner s = null;
        try {
            s = new Scanner(f);
        }
        catch (FileNotFoundException e) {
            System.out.println("File not found.");
            System.exit(1);
        }
        ArrayList<String> fileData = new ArrayList<String>();
        while (s.hasNextLine())
            fileData.add(s.nextLine());

        return fileData;
    }


    }
