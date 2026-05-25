public class CheckClick {
    public static boolean checkClick(int clickX, int clickY, double bX, double bY, double bW, double bH, double px, double py, double pw, double ph){
        double minX = bX + (bW * px);
        double maxX = minX + (bW * pw);
        double minY = bY + (bH * py);
        double maxY = minY + (bH * ph);
        return (clickX>=minX&&clickX<=maxX&&clickY>=minY&&clickY<=maxY);
    }
}
