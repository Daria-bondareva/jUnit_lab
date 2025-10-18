package chnu.edu.kn.bondareva;

import org.junit.Assert;
import org.junit.Test;

import static org.junit.Assert.*;

/*
  @author   User
  @project   lab-testing-2
  @class  SquareTest
  @version  1.0.0
  @since 18.10.2025 - 16.00
*/public class SquareTest {

    @Test
    public void getArea(){
        Square square = new Square(3);
        int area = square.getArea();
        Assert.assertEquals(9, area);
    }

    @Test
    public void getDiagonal(){
        Square square = new Square(5);
        double diagonal = square.getDiagonal();
        Assert.assertEquals(7.071, diagonal, 0.001);
    }

    @Test
    public void getPerimeter(){
        Square square = new Square(4);
        int perimeter = square.getPerimeter();
        Assert.assertEquals(16, perimeter);
    }

    @Test
    public void getAngleDegrees(){
        Square square = new Square(1);
        int degrees = square.getAngleDegrees();
        Assert.assertEquals(90, degrees);
    }

    @Test
    public void getAngleRadians() {
        Square square = new Square(1);
        double radians = square.getAngleRadians();
        Assert.assertEquals(Math.PI / 2, radians, 0.0001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void throwsExceptionOnNegativeSide() {
        new Square(-1);
    }

    @Test
    public void canFitInCircle_True_WhenSquareFits() {
        Square square = new Square(10);
        AdditionalCircle additionalCircle = new AdditionalCircle(8);
        Assert.assertTrue(square.canFitInCircle(additionalCircle));
    }

    @Test
    public void canFitInCircle_False_WhenSquareDontFits() {
        Square square = new Square(12);
        AdditionalCircle additionalCircle = new AdditionalCircle(8);
        Assert.assertFalse(square.canFitInCircle(additionalCircle));
    }


}