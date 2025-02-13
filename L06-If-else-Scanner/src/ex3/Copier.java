package ex3;

import java.net.SocketTimeoutException;

public class Copier {
    private int paperCount;
    private boolean paperStuck;

    public Copier(){}
    public Copier(int paperCount){
        this.paperCount = paperCount;
    }

    public void insertPaper(int amount){
        if(paperCount>=500 || paperStuck){
            System.out.println("Error");
        }
        else{
            paperCount += amount;
        }
    }

    public int getPaperCount(){
        return paperCount;
    }

    public void makeCopy(){
        if(paperCount==0 || paperStuck){
            System.out.println("Error");
        }
        else{
            paperCount--;
        }
    }

    public void makeCopy(int copies){
        if(paperCount==0 || paperStuck){
            System.out.println("Error");
        }
        else if(copies>paperCount){
            paperCount = 0;
            System.out.println("Error");
        }
        else{
            paperCount -= copies;
        }
    }

    public void makePaperJam(){
        paperStuck = true;
    }

    public void fixJam(){
        paperStuck = false;
    }

}
