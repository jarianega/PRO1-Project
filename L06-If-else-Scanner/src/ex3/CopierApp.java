package ex3;

public class CopierApp {
    public static void main(String[] args) {
        Copier copier = new Copier(300);
        copier.makePaperJam();
        copier.fixJam();
        copier.insertPaper(50);
        System.out.println(copier.getPaperCount());
        copier.makeCopy();
        System.out.println(copier.getPaperCount());
        copier.makeCopy(400);
    }
}
