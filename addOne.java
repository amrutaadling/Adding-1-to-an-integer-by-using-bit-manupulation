public class addOne {
    public static int add(int n) {
        return -(~n);
    }
    public static void main(String[] args) {
        System.out.println(add(6));
    }
}
