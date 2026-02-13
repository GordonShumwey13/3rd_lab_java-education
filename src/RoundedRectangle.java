public class RoundedRectangle extends Rectangle {

    private double r;

    public RoundedRectangle(double a, double b, double r) {

        super(a, b);
        this.r = r;
    }

    @Override
    public double getPerimeter() {

        double p = super.getPerimeter();

        return p - 8 * r + 2 * Math.PI * r;
    }

    @Override
    public double getArea() {

        double s = super.getArea();

        return s - 4 * r * r + Math.PI * r * r;
    }

    @Override
    public void doubleSize() {

        super.doubleSize();
        r *= 2;
    }

    @Override
    public String getInfo() {

        return "Прямокутник з округленими кутами:" +
                "\nСторона A: " + a +
                "\nСторона B: " + b +
                "\nРадіус: " + r +
                "\nПериметр: " + getPerimeter() +
                "\nПлоща: " + getArea();
    }
}
