import java.awt.Rectangle;
import java.util.ArrayList;

public class BigRectLister {
    public static void main(String[] args)
    {
        BigRectangleFilter rMeasure = new BigRectangleFilter();
        ArrayList<Rectangle> rectangles = new ArrayList<>();

        //10 Rectangles
        rectangles.add(new Rectangle(1, 2));
        rectangles.add(new Rectangle(2, 3));
        rectangles.add(new Rectangle(3, 4));
        rectangles.add(new Rectangle(4, 5));
        rectangles.add(new Rectangle(5, 6));
        rectangles.add(new Rectangle(6, 7));
        rectangles.add(new Rectangle(7, 8));
        rectangles.add(new Rectangle(1, 3));
        rectangles.add(new Rectangle(2, 2));
        rectangles.add(new Rectangle(10, 10));

        //List rectangles with perimeter over 10
        for (Object x : rectangles){
            if (rMeasure.accept(x)){
                System.out.println(x);
            }
        }

    }
}
