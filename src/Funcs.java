public class Funcs {
    public static double simpleSmoothing(double numerator, double denominator,int classes) {
        return (numerator + 1) / (denominator + classes);
    }
}
