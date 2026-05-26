import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;

public class ImportFile {

    public static void importFile(Main main) {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(main) == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            try {
                BufferedImage image = ImageIO.read(file);

                for (int i = 0; i < main.rows; i++) {
                    for (int j = 0; j < main.cols; j++) {
                        int y = i * main.cellSize + main.cellSize / 2;
                        int x = j * main.cellSize + main.cellSize / 2;
                        if (x < image.getWidth() && y < image.getHeight()) {
                            int rgb = image.getRGB(x, y);
                            Color color = new Color(rgb);
                            main.grid[i][j].setFillColor(color);
                        }
                    }
                }
                main.repaint();
                JOptionPane.showMessageDialog(main, "Image imported successfully");
            } catch (IOException e) {
                JOptionPane.showMessageDialog(main, "Error importing image: " + e.getMessage());
            }
        }
    }

    public static void autoImport(Main main, String filename) {
        try {
            BufferedImage image = ImageIO.read(new File(filename));
            for (int i = 0; i < main.rows; i++) {
                for (int j = 0; j < main.cols; j++) {
                    int y = i * main.cellSize + main.cellSize / 2;
                    int x = j * main.cellSize + main.cellSize / 2;
                    if (x < image.getWidth() && y < image.getHeight()) {
                        int rgb = image.getRGB(x, y);
                        Color color = new Color(rgb);
                        main.grid[i][j].setFillColor(color);
                    }
                }
            }
            main.repaint();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
