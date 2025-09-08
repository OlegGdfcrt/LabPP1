public class TaylorSinCalculator {
    public double computeTaylor(double x, double epsilon) {
        if (Math.abs(x) < epsilon) {
            return 1.0;
        }

        double sum = 1.0;
        double term = 1.0;
        int n = 0;

        while (Math.abs(term) >= epsilon) {
            n++;
            term *= -x * x / ((2 * n + 1) * (2 * n));
            sum += term;
        }

        return sum;
    }
}
