public class Ex2App {
    public static void main(String[] args) {
        for(int x = 1; x <= 100; x = x + 2){
            System.out.println(x);
        }

        System.out.println();

        for(int y = 300; y >= 3; y--){
            if(y%3==0){
                System.out.println(y);
            }
        }
    }
}
