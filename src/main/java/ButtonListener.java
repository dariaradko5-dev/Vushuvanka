import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ButtonListener extends MouseAdapter {
    private Main main;
    public ButtonListener(Main main) {
        this.main = main;
    }
    public void mousePressed(MouseEvent e) {
        int x = e.getX();
        int y = e.getY();
        double symX=main.getSymX();
        double symY=main.getSymY();
        double symW=main.getSymW();
        double symH=main.getSymH();
        if(CheckClick.checkClick(x,y,symX, symY, symW, symH, 0.05, 0.1, 0.9, 0.2)){
            main.setVerticalSymmetry(!main.isVerticalSymmetry());
            main.setHorizontalSymmetry(false);
            main.setFullSymmetry(false);
            return;
        }
        if(CheckClick.checkClick(x,y,symX, symY, symW, symH, 0.05, 0.4, 0.9, 0.2)) {
            main.setHorizontalSymmetry(!main.isHorizontalSymmetry());
            main.setVerticalSymmetry(false);
            main.setFullSymmetry(false);
            return;
        }
        if(CheckClick.checkClick(x,y,symX, symY, symW, symH, 0.05, 0.65, 0.9, 0.2)) {
            main.setFullSymmetry(!main.isFullSymmetry());
            return;
        }

         double buttonX=main.getButtonsX();
         double buttonY=main.getButtonsY();
         double buttonW=main.getButtonsW();
         double buttonH=main.getButtonsH();
         if(CheckClick.checkClick(x,y,buttonX, buttonY, buttonW, buttonH, 0.55, 0.55, 0.4, 0.35)) {
             main.setFullSymmetry(false);
             main.setHorizontalSymmetry(false);
             main.setVerticalSymmetry(false);
             main.setNowColor(Color.WHITE);
             return;
         }
         if(CheckClick.checkClick(x,y,buttonX, buttonY, buttonW, buttonH, 0.05, 0.55, 0.4, 0.35)) {
             for(int i=0;i<main.rows;i++) {
                 for(int j=0;j<main.cols;j++) {
                     main.grid[i][j].setFillColor(Color.WHITE);
                 }
             }
             main.repaint();
             return;
         }
    if(CheckClick.checkClick(x,y,buttonX, buttonY, buttonW, buttonH, 0.55, 0.1, 0.4, 0.35)) {
    ImportFile.importFile(main);
    return;
    }
    if(CheckClick.checkClick(x,y,buttonX, buttonY, buttonW, buttonH, 0.05, 0.1, 0.4, 0.35)) {
        SaveFile.save(main);
        return;
    }
    }
}
