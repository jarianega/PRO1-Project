package opg5;

import java.util.ArrayList;

public class Series {
    private String title;
    private ArrayList<String> cast = new ArrayList<>();
    private ArrayList<Episode> episodes = new ArrayList<>();

    public Series(String title, ArrayList<String> cast){
        this.title = title;
        this.cast = cast;
    }

    public String getTitle() {
        return title;
    }

    public ArrayList<String> getCast() {
        return cast;
    }

    public Episode createEpisode(int number, ArrayList<String> guestActors, int lengthMinutes){
        Episode episode = new Episode(number, guestActors, lengthMinutes);
        episodes.add(episode);
        return episode;
    }

    /**
     * Return the total length (in minutes) of all the
     * episodes in the series.
     */
    public int totalLength(){
        int totalLength = 0;
        for(int i = 0; i < episodes.size(); i++){
            totalLength += episodes.get(i).getLength();
        }
        return totalLength;
    }

    /**
     * Return the total list of all guest actors from all episodes.
     */
    public ArrayList<String> getGuestActors(){
        ArrayList<String> guestActors = new ArrayList<>();
        for(Episode episode : episodes){
            for(String guestActor : episode.getGuestCast()){
                guestActors.add(guestActor);
            }
        }
        return guestActors;
    }
}
