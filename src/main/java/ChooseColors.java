import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ChooseColors extends MouseAdapter {
    private Main main;
    private static final double COLOR_WIDTH=0.25;
    private static final double COLOR_HEIGHT=0.3;
    public ChooseColors(Main main) {
        this.main=main;
    }
    public void mousePressed(MouseEvent e){
        int width=main.getWidth();
        int height=main.getHeight();
        int offset= (int)main.getOffset();
    double xPallete=offset+(main.cols*main.cellSize)+width*0.07;
    double yPallete=offset;
    double wPalette=width/3.5;
    double hPalette=width/5.5;
        if(checkClick(e,xPallete,yPallete,wPalette, hPalette, 0.1, 0.20)){
            Color color=new Color(146, 2, 5, 255);
            main.setNowColor(color);
            main.repaint();
            return;
        }
        if(checkClick(e,xPallete,yPallete,wPalette, hPalette, 0.40, 0.20)){
            main.setNowColor(Color.BLACK);
            main.repaint();
            return;
        }
        if(checkClick(e,xPallete,yPallete,wPalette, hPalette, 0.65, 0.20)) {
            Color color=new Color(7, 117, 73, 255);
            main.setNowColor(color);
            main.repaint();
            return;
        }
        if(checkClick(e,xPallete,yPallete,wPalette, hPalette, 0.1, 0.58)) {
            Color color=new Color(26, 70, 140, 255);
            main.setNowColor(color);
            main.repaint();
            return;
        }
        if(checkClick(e,xPallete,yPallete,wPalette, hPalette, 0.40, 0.58)) {
            Color color=new Color(172, 204, 228, 255);
            main.setNowColor(color);
            main.repaint();
            return;
        }
        if(checkClick(e,xPallete,yPallete,wPalette, hPalette, 0.65, 0.58)) {
            Color color=new Color(243, 225, 142, 255);
            main.setNowColor(color);
            main.repaint();
            return;
        }
}
private boolean checkClick(MouseEvent e, double xPallete,double yPallete, double wPalette, double hPalette, double curX, double curY){
    int x=e.getX();
    int y=e.getY();
    double minX=xPallete+(wPalette*curX);
    double maxX=xPallete+(wPalette*(curX+COLOR_WIDTH));
    double minY=yPallete+(hPalette*curY);
    double maxY=yPallete+(hPalette*(curY+COLOR_HEIGHT));
     return (x>minX && x<maxX && y>minY && y<maxY);
}
}
