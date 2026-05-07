import java.awt.*;
import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;
import java.util.Random;
import javax.swing.JPanel;

public class DrawPanel extends JPanel implements MouseListener {

    private BrickLayout layout;
private long originalTime;
private int startingRow=0;
private int currentRow;
private Random rand;
private int[][] grid;

    public DrawPanel() {
        rand = new Random();
        this.addMouseListener(this);
        originalTime= System.currentTimeMillis();
        layout = new BrickLayout("src/input_file");
        grid = layout.getGrid();
        grid[startingRow][0]=1;
        currentRow = startingRow;

    }
    private int brick = 0;


    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
long time = System.currentTimeMillis();

if((time-originalTime)>100)
{
    grid[currentRow][0]=0;
    currentRow++;
    if(currentRow == grid.length)
    {
        currentRow = 0;
    }
    grid[currentRow][0]=1;
    originalTime = System.currentTimeMillis();
}



        Graphics2D g2 = (Graphics2D) g;
        int x = 10;
        int y = 10;
        for (int r = 0; r < 30; r++) {
            for (int c = 0; c < 40; c++) {

                // if this spot in the grid is set to 1, color it red
                g.drawRect(x, y, 20, 20);

                if (grid[r][c] == 1) {
                    g2.setColor(Color.RED);
                    g2.fillRect(x, y, 20, 20);
                    g2.setColor(Color.BLACK);
                }

                x += 24;
            }
            x = 10;
            y += 24;
        }

    }


    @Override
    public void mouseClicked(MouseEvent e) {
        brick++;
        layout.dropOneBrick(brick);


    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }


}