import java.awt.*;

public class BigRectangleFilter implements filter{

    @Override
    public boolean accept(Object x) {
        if(x instanceof Rectangle) {
            Rectangle rect = (Rectangle) x;
            double perimeter = 2 * (rect.width + rect.height);
            return perimeter > 10;
        }
        return false;
    }
}
