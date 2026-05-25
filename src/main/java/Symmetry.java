import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Symmetry {
    private Main main;

    public static void applySymmetry(int row, int col, Color color, Main main) {
        boolean verticalSymmetry = main.isVerticalSymmetry();
        boolean horizontalSymmetry = main.isHorizontalSymmetry();
        boolean fullSymmetry = main.isFullSymmetry();
        if (fullSymmetry || verticalSymmetry) {
            int symmetryCol = main.cols-1-col;
            main.grid[row][symmetryCol].setFillColor(color);
        }
        if(fullSymmetry || horizontalSymmetry) {
            int symmetryRow = main.rows-1-row;
            main.grid[symmetryRow][col].setFillColor(color);
        }
        if(fullSymmetry||(horizontalSymmetry&&verticalSymmetry)) {
            int symmetryCol = main.cols-1-col;
            int symmetryRow = main.rows-1-row;
            main.grid[symmetryRow][symmetryCol].setFillColor(color);

        }
    }
}

