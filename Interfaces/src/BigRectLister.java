import java.util.ArrayList;
import java.awt.*;

public class BigRectLister {
    public static void main(String[] args) {

        BigRectangleFilter rFilter = new BigRectangleFilter();
        ArrayList<Object> rectList = new ArrayList<>();

        rectList.add(new Rectangle(5, 5));
        rectList.add(new Rectangle(10, 5));
        rectList.add(new Rectangle(15, 5));
        rectList.add(new Rectangle(20, 5));
        rectList.add(new Rectangle(25, 5));

        for(Object x : rectList){
            System.out.println(rFilter.accept(x));
        }
    }
}
