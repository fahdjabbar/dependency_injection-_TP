import java.sql.SQLOutput;

public class Pdf implements IMedia{

    public Pdf(){}
    private void afficher() {
        System.out.println("Lisant Pdf");
    }

    @Override
    public void read() {
        this.afficher();
    }
}
