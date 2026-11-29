public class Chapter10_2 extends Chapter10_1 {
    private String looks;

    Chapter10_2(String name, String color, String looks) {
        super(name,color);
        this.looks = looks;
    }

    public void printData() {
        super.printData();
        System.out.println("実に" + this.looks + "です");
    }
}
