class RectangleApp {

    private Rectangle rect;
    private RoundedRectangle roundRect;

    public RectangleApp() {
        this.rect = new Rectangle(4, 6);
        this.roundRect = new RoundedRectangle(4, 6, 1);
    }

    public void run() {
        System.out.println("===== ПОЧАТКОВІ ДАНІ =====");
        printInfo();

        rect.doubleSize();
        roundRect.doubleSize();

        System.out.println("\n===== ПІСЛЯ ЗБІЛЬШЕННЯ =====");
        printInfo();
    }

    private void printInfo() {
        System.out.println("\n" + rect.getInfo());
        System.out.println();
        System.out.println(roundRect.getInfo());
    }
}
