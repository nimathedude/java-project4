import javax.swing.*;

public class Piece {
    private int power ;
    private int range ;
    private int start_x ;
    private int start_y ;

    private int x;
    private int y;
    private ImageIcon image;
    private String religion ;

    private int boost ;


    //----------------------------------CONSTRUCTOR--------------------------------------

    public Piece(int power, int range, int start_x, int start_y, ImageIcon image , String religion) {
        this.power = power;
        this.range = range;
        this.start_x = start_x;
        this.start_y = start_y;
        this.image = image;
        this.religion = religion;
        // x & y are just like start x and start y in the beginning
        this.x=start_x;
        this.y=start_y;
    }

    //------------------------------------------GETTERS---------------------------------------


    public int getBoost() {
        return boost;
    }

    public int getPower() {
        return power;
    }

    public int getRange() {
        return range;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public ImageIcon getImage() {
        return image;
    }

    public int getStart_x() {
        return start_x;
    }

    public int getStart_y() {
        return start_y;
    }

    public String getReligion() {
        return religion;
    }
    //------------------------------------------SETTERS---------------------------------------

    public void setPower(int power) {
        this.power = power;
    }

    public void setRange(int range) {
        this.range = range;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void setImage(ImageIcon image) {
        this.image = image;
    }

    public int getMainPower() {
        return 0;
    }
}
