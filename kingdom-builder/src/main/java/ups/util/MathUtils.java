package ups.util;


/**
 * Class used to map values
 * @author Felix
 */
public class MathUtils {

    // Map one range of values to another range of values
    public static double MapValues(double value, double start, double stop, double targetStart, double targetStop) {
        return targetStart + (targetStop - targetStart) * ((value - start) / (stop - start));
    }

}
