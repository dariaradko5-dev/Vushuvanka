import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MoveMouse extends MouseAdapter {
    private Main main;
    public MoveMouse(Main main) {
        this.main=main;
    }
public void mousePressed(MouseEvent e) {
    int offset=main.getOffset();
    int x = e.getX()-offset;
    int y = e.getY()-offset;
    int col = x / main.cellSize;
    int row = y /main.cellSize;
    if (row >= 0 && row < main.rows && col >= 0 && col < main.cols) {
        Color color;
        if(main.getCurrentState().equals("elastic")){
            color=Color.WHITE;
        }
        else{
            color=main.getNowColor();
        }
        Symmetry.applySymmetry(row, col, color, main);
        main.grid[row][col].setFillColor(color);
    }
}
public void mouseDragged(MouseEvent e){
        mousePressed(e);
    }
}
