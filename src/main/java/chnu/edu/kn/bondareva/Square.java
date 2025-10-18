package chnu.edu.kn.bondareva;/*
  @author   User
  @project   lab-testing-2
  @class  Square
  @version  1.0.0 
  @since 18.10.2025 - 15.42
*/

public class Square {
    private int side;

    public Square(int side) {
        if (side <= 0) {
            throw new IllegalArgumentException("Side must be positive");
        }
        this.side = side;
    }

    public int getSide() {
        return side;
    }

    public void setSide(int side) {
        this.side = side;
    }

    public int getArea(){
        return side * side;
    }

    public double getDiagonal(){
        return Math.sqrt(2) * side;
    }

    public int getPerimeter(){
        return 4 * side;
    }

    public int getAngleDegrees(){
        return 90;
    }

    public boolean canFitInCircle(AdditionalCircle additionalCircle){
        double halfDiagonal = getDiagonal() / 2;
        return halfDiagonal <= additionalCircle.getRadius();
    }

    public double getAngleRadians(){
        return Math.PI / 2;
    }

    @Override
    public String toString() {
        return "Square{" +
                "side=" + side +
                '}';
    }
}
