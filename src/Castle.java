import javax.swing.*;

public class Castle extends Piece {
    private int power ;
    private int range ;
    private int start_x ;
    private int start_y ;

    private int x;
    private int y;
    private ImageIcon image;

    private String religion ;
    private int boost = 1;




    //----------------------------------CONSTRUCTOR--------------------------------------

    public Castle(int power, int range, int start_x, int start_y, ImageIcon image , String religion) {
        super(power, range, start_x, start_y, image , religion);
        this.x = start_x;
        this.y = start_y;
        this.religion = religion;

    }


    //------------------------------------------GETTERS---------------------------------------
    @Override
    public int getMainPower(){
        return 1;
    }
    @Override
    public int getBoost() { return boost; }
    @Override
    public int getPower() {
        return power;
    }

    @Override
    public int getRange() {
        return range;
    }

    @Override
    public int getStart_x() {
        return start_x;
    }

    @Override
    public int getStart_y() {
        return start_y;
    }

    @Override
    public int getX() {
        return x;
    }

    @Override
    public int getY() {
        return y;
    }

    @Override
    public ImageIcon getImage() {
        return image;
    }

    @Override
    public String getReligion() {
        return religion;
    }

    //------------------------------------------SETTERS---------------------------------------

    @Override
    public void setPower(int power) {
        this.power = power;
    }

    @Override
    public void setRange(int range) {
        this.range = range;
    }

    @Override
    public void setX(int x) {
        this.x = x;
    }

    @Override
    public void setY(int y) {
        this.y = y;
    }

    @Override
    public void setImage(ImageIcon image) {
        this.image = image;
    }
}
