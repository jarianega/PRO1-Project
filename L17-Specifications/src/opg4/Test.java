package opg4;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Test {
    public static void main(String[] args) {
        Svømmer svømmer = new Svømmer("Mathias", LocalDate.of(1991, 5, 21), "LEGO svømmeklub", new ArrayList<Double>(List.of(10.5, 9.8, 7.3, 5.0, 6.7, 4.0)));
        System.out.println(svømmer.bedsteTid());
        System.out.println(svømmer.gennemsnitsTid());
        System.out.println(svømmer.snitUdenDårligste());
    }
}
