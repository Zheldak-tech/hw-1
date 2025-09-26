package kz.kaznu.kirill;

public class MainApp {
    public static void main(String[] args) {
        greetings();
        checkSign(3, 4, 5);
        selectColor(21);
        compareNumbers(15, 35);
        addOrSubtractAndPrint(100, 15, false);
        addOrSubtractAndPrint(100, 15, true);
    }
    public static void greetings() {
        System.out.println("Hello\nWorld\nfrom\nJava");
    }
    public static void checkSign(int a, int b, int c) {
        if (a + b + c <= 0) {
            System.out.println("Сумма отрицательна");
        } else {
            System.out.println("Сумма положительна");
        }
    }
    public static void selectColor(int data) {
        if (data<=10) {
            System.out.println("Red");
        }
        if (data<=20 && data>10) {
            System.out.println("Yellow");
        }
        if (data > 20) {
            System.out.println("Green");
        }
    }
    public static void compareNumbers(int a, int b) {
        if (a>b) {
            System.out.println("a>b");
        } else {
            System.out.println("a<b");
        }
    }
    public static void addOrSubtractAndPrint(int initValue, int delta, boolean increment) {
        if (increment) {
            System.out.println(initValue+delta);
        } else {
            System.out.println(initValue-delta);
        }
    }
}
