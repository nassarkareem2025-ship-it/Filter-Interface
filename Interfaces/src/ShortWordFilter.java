import java.awt.Rectangle;

public class ShortWordFilter implements filter {


    @Override
    public boolean accept(Object x) {
        if(x instanceof String) {
            return x.toString().length() < 5;}
        return false;
    }

}
