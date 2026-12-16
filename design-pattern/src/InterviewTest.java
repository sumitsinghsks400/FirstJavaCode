public class InterviewTest {

    public static void main(String[] args) {
        f1();
        f1(null);
    }
    static void f1(int... num) {
        System.out.println(num.length);
    }

}
