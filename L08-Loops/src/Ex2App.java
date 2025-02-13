public class Ex2App {
    public static void main(String[] args) {
        int x = 2;
        int sum = 0;
        while (x <= 100) {
            sum = sum + x;
            x = x + 2;
        }
        System.out.println(sum);

        int y = 1;
        int sum2 = 0;
        while(y <= 10){
            sum2 = sum2 + y*y;
            y++;
        }
        System.out.println(sum2);

        int n = 0;
        double sum3 = 0;
        while(n<=20){
            sum3 = sum3 + Math.pow(2, n);
            n++;
        }
        System.out.println(sum3);
    }
}
