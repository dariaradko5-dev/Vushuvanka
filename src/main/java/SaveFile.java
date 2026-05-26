import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class SaveFile {
    public static void save(Main main){
        JFileChooser fileChooser = new JFileChooser();
        if (fileChooser.showSaveDialog(main) == JFileChooser.APPROVE_OPTION){
            File file = fileChooser.getSelectedFile();
            if(!file.getName().endsWith(".png")){
                file = new File(file.getAbsolutePath()+".png");
            }
            int imageWidth= main.cols* main.cellSize;
            int imageHeight= main.rows* main.cellSize;
            BufferedImage image = new BufferedImage(imageWidth, imageHeight, BufferedImage.TYPE_INT_RGB);
            Graphics g = image.getGraphics();

    for(int i=0; i< main.rows; i++) {
        for(int j=0; j< main.cols; j++) {
           g.setColor(main.grid[i][j].getFillColor());
           g.fillRect(j* main.cellSize, i* main.cellSize, main.cellSize, main.cellSize);
        }
    }
    g.dispose();
    try{
        ImageIO.write(image, "png", file);
        JOptionPane.showMessageDialog(main,"Image saved successfully");
    }catch(IOException e) {
        JOptionPane.showMessageDialog(main,"Error saving image: "+e.getMessage());
}
    }
}
}
