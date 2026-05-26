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
        int x=e.getX();
        int y=e.getY();
    double xPallete= main.getPaletteX();
    double yPallete= main.getPaletteY();
    double wPalette=main.getPaletteW();
    double hPalette=main.getPaletteH();
        if(CheckClick.checkClick(x,y,xPallete,yPallete,wPalette, hPalette, 0.1, 0.20, 0.25, 0.3)){
            main.setNowColor(new Color(146, 2, 5, 255));
            return;
        }
        if(CheckClick.checkClick(x,y,xPallete,yPallete,wPalette, hPalette, 0.40, 0.20,0.25,0.3)){
            main.setNowColor(Color.BLACK);
            main.repaint();
            return;
        }
        if(CheckClick.checkClick(x,y,xPallete,yPallete,wPalette, hPalette, 0.65, 0.20,0.25,0.3)) {
            Color color=new Color(7, 117, 73, 255);
            main.setNowColor(color);
            main.repaint();
            return;
        }
        if(CheckClick.checkClick(x, y,xPallete,yPallete,wPalette, hPalette, 0.1, 0.58, 0.25,0.3)) {
            Color color=new Color(26, 70, 140, 255);
            main.setNowColor(color);
            main.repaint();
            return;
        }
        if(CheckClick.checkClick(x, y,xPallete,yPallete,wPalette, hPalette, 0.40, 0.58, 0.25,0.3)) {
            Color color=new Color(172, 204, 228, 255);
            main.setNowColor(color);
            main.repaint();
            return;
        }
        if(CheckClick.checkClick(x,y,xPallete,yPallete,wPalette, hPalette, 0.65, 0.58,0.25,0.3)) {
            Color color=new Color(243, 225, 142, 255);
            main.setNowColor(color);
            main.repaint();
            return;
        }
}

}
