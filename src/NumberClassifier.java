public class NumberClassifier {
    public static String classify(int n) {
        if (n < 0) return "Negative";
        if (n == 0) return "Zero";
        if (n <= 10) return "Small";
        return "Large";
    }
}