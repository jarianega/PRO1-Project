package p51;

public class Date {
    private int month;
    private int day;

    public Date(int month, int day){
        this.month = month;
        this.day = day;
    }

    public String getSeason(){
        String season;
        if(month>=1 && month<=3){
            season = "Winter";
        }
        else if(month>=4 && month<=6){
            season = "Spring";
        }
        else if(month>=7 && month<=9){
            season = "Summer";
        }
        else if(month>=10 && month<=12){
            season = "Fall";
        }
        else{
            season = null;
        }

        if(month%3==0 && day>=21){
            if(season.equals("Winther")){
                season = "Spring";
            }
            else if(season.equals("Spring")){
                season = "Summer";
            }
            else if(season.equals("Summer")) {
                season = "Fall";
            }
            else{
                season = "Winter";
            }
        }

        return season;
    }
}
