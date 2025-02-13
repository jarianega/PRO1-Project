package ex1;

import java.util.ArrayList;
import java.util.List;

public class Test {
    public static void main(String[] args) {
        Hund hund1 = new Hund("hund1", false, 2000, Race.PUDDEL);
        Hund hund2 = new Hund("hund2", true, 2000, Race.PUDDEL);
        Hund hund3 = new Hund("hund3", true, 2000, Race.TERRIER);
        Hund hund4 = new Hund("hund4", false, 2000, Race.BOKSER);
        Hund hund5 = new Hund("hund5", false, 2000, Race.TERRIER);

        ArrayList<Hund> hunde = new ArrayList<>(List.of(hund1,hund2,hund3,hund4,hund5));

        System.out.println(samletPris(hunde, Race.PUDDEL));
    }

    public static int samletPris(ArrayList<Hund> hunde, Race race){
        int totalPris = 0;
        for(Hund hund : hunde){
            if(hund.getRace() == race){
                totalPris += hund.getPris();
            }
        }
        return totalPris;
    }
}
