package e516;

public class Card {
    private String cardNotation;

    public Card(String cardNotation){
        this.cardNotation = cardNotation;
    }

    public String getDescription(){
        String rank;
        String suit;
        int x = 1;
        int y = 2;
        if(cardNotation.substring(0, 1).equals("A")){
            rank = "Ace ";
        }
        else if(cardNotation.substring(0, 1).equals("2")){
            rank = "Two ";
        }
        else if(cardNotation.substring(0, 1).equals("3")){
            rank = "Three ";
        }
        else if(cardNotation.substring(0, 1).equals("4")){
            rank = "Four ";
        }
        else if(cardNotation.substring(0, 1).equals("5")){
            rank = "Five ";
        }
        else if(cardNotation.substring(0, 1).equals("6")){
            rank = "Six ";
        }
        else if(cardNotation.substring(0, 1).equals("7")){
            rank = "Seven ";
        }
        else if(cardNotation.substring(0, 1).equals("8")){
            rank = "Eight ";
        }
        else if(cardNotation.substring(0, 1).equals("9")){
            rank = "Nine ";
        }
        else if(cardNotation.substring(0, 2).equals("10")){
            rank = "Ten ";
            x = x+1;
            y = y+1;
        }
        else if(cardNotation.substring(0, 1).equals("J")){
            rank = "Jack ";
        }
        else if(cardNotation.substring(0, 1).equals("Q")){
            rank = "Queen ";
        }
        else if(cardNotation.substring(0, 1).equals("K")){
            rank = "King ";
        }
        else{
            rank = null;
        }

        if(cardNotation.substring(x, y).equals("D")){
            suit = "of Diamonds";
        }
        else if(cardNotation.substring(x, y).equals("H")){
            suit = "of Hearts";
        }
        else if(cardNotation.substring(x, y).equals("S")){
            suit = "of Spades";
        }
        else if(cardNotation.substring(x, y).equals("C")){
            suit = "of Clubs";
        }
        else{
            suit = null;
        }

        if(rank==null || suit==null){
            return "Unknown";
        }

        return rank + suit;
    }
}
