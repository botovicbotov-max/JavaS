package Figurs;


public class Figur {
    double a, b;

    public Figur(double a, double b) {
        this.a = a;
        this.b = b;
    }

    public double pl() {
        return this.a * this.b;
    }

    public static double p(double a, double b, double c) {
        return (a + b + c) / 2;
    }

    public static double heronArea(double a, double b, double c) {
        double p = p(a, b, c);
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }
}
