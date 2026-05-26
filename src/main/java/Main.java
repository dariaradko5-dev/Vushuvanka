import acm.graphics.GImage;
import acm.graphics.GRect;
import acm.program.GraphicsProgram;
import lombok.Getter;
import lombok.Setter;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class Main extends GraphicsProgram {
    public int width=1200;
    public int height=800;
    public int rows=25;
    public int cols=rows;

    public GRect[][] grid=new GRect[rows][cols];
    @Getter @Setter
    public Color nowColor= new Color(146, 2, 5, 255);
    @Getter
    private int offset = (int) (width * 0.05);
    double availableGridWidth=width * 0.5;
    double availableGridHeight=height-(offset * 2) - (height * 0.07);
    @Getter
    public int cellSize =(int) Math.min(availableGridWidth / cols, availableGridHeight / rows);
    @Getter
    private double paletteX, paletteY, paletteW, paletteH;
    @Getter
    private double symX, symY, symW, symH;
    @Getter
    private double buttonsX, buttonsY, buttonsW, buttonsH;
    @Getter @Setter
    private boolean verticalSymmetry=false;
    @Getter @Setter
    private boolean horizontalSymmetry = false;
    @Getter @Setter
    private boolean fullSymmetry = false;
    public void init(){
        setSize(width,height);

        GImage background=new GImage("background.png");
        background.setSize(width,height);
        add(background);
        drawGrid();
        ImportFile.autoImport(this, "вишивкаДарія.png");
        double panelWidth =Math.min(width*0.375, height*0.575);
        paletteX=width-panelWidth-offset;
        paletteY=offset;
        paletteW=panelWidth;
        GImage colors=new GImage("colors.png",paletteX, paletteY);
        paletteH=(colors.getHeight()/colors.getWidth())*paletteW;
        colors.setSize(paletteW, paletteH);
        add(colors);

        double gap=panelWidth*0.04;
        double widthOneBotton=(panelWidth-gap)*0.5;
        symW=widthOneBotton;
        symX=paletteX;
        symY=paletteY+paletteH+height*0.04;
        GImage symbuttons=new GImage("sym.png",symX, symY);
        symH=(symbuttons.getHeight()/symbuttons.getWidth())*symW;
        symbuttons.setSize(symW, symH);
        add(symbuttons);

        buttonsW=symW;
        buttonsX=symX+symW+gap;
        buttonsY=symY;
        GImage buttons=new GImage("button.png",buttonsX, buttonsY);
        buttonsH=(buttons.getHeight()/buttons.getWidth())*buttonsW;
        buttons.setSize(buttonsW, buttonsH);
        add(buttons);
        ButtonListener buttonListener=new ButtonListener(this);
        getGCanvas().addMouseListener(buttonListener);
        MoveMouse listener=new MoveMouse(this);
        ChooseColors palette=new ChooseColors(this);
        addMouseListeners(listener);
        getGCanvas().addMouseListener(palette);
    }
    private void drawGrid(){
        Color color=new Color(151, 206, 228, 255);
        GRect border=new GRect(offset-5,offset-5, cellSize*cols+10,cellSize*rows+10);
        border.setColor(color);
        border.setFilled(true);
        add(border);
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                int x=offset+j*cellSize;
                int y=offset+i*cellSize ;
                GRect cell=new GRect(x,y,cellSize,cellSize);
                cell.setColor(Color.LIGHT_GRAY);
                cell.setFillColor(Color.WHITE);
                cell.setFilled(true);
                add(cell);
                grid[i][j]=cell;
            }
        }
    }
    public static void main(String[] args) {
        new Main().start(args);
    }

}
