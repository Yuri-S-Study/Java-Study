public class Chapter10_1 {
    private String name;
    private String color;

    Chapter10_1(String name, String color) {
        this.name = name;
        this.color = color;
    }
    public void printData() {
        System.out.println("彼女が履いているのは" + this.name + "です");
        System.out.println("色は" + this.color + "です");
    }
}
