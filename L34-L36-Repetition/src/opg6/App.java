package opg6;

import java.util.Arrays;

public class App {
    public static void main(String[] args) {
        Customer[] customers = {new Customer("fornavn", "aefternavn"),
                        new Customer("fornavn", "befternavn"),
                        new Customer("fornavn", "cefternavn"),
                        new Customer("fornavn", "defternavn"),
                        new Customer("fornavn", "fefternavn"),
                        new Customer("fornavn", "gefternavn"),
                        new Customer("fornavn", "hefternavn"),
                        null};

        Customer customer = new Customer("fornavn", "eefternavn");

        System.out.println(Arrays.toString(customers));
        indsætKunde(customers, customer);
        System.out.println(Arrays.toString(customers));
    }

    /**
     * Indsætter kunde i kunder.
     * Pre: kunder er sorteret
     */
    public static void indsætKunde(Customer[] kunder, Customer kunde){
        Customer[] kunderTemp = new Customer[kunder.length];

        boolean found = false;
        int i = 0;
        while(!found && i < kunderTemp.length){
            if(kunde.compareTo(kunder[i]) < 0){
                kunderTemp[i] = kunde;
                i++;
                found = true;
            } else{
                kunderTemp[i] = kunder[i];
                i++;
            }
        }

        while(i < kunderTemp.length){
            kunderTemp[i] = kunder[i-1];
            i++;
        }

        for(int j = 0; j < kunder.length; j++){
            kunder[j] = kunderTemp[j];
        }
    }
}
