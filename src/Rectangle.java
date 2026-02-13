public class Rectangle {

    protected double a;
    protected double b;

    public Rectangle(double a, double b) {
        this.a = a;
        this.b = b;
    }

    public double getPerimeter() {
        return 2 * (a + b);
    }

    public double getArea() {
        return a * b;
    }

    public void doubleSize() {
        a *= 2;
        b *= 2;
    }

    public String getInfo() {

        return "Прямокутник:" +
                "\nСторона A: " + a +
                "\nСторона B: " + b +
                "\nПериметр: " + getPerimeter() +
                "\nПлоща: " + getArea();
    }
}
