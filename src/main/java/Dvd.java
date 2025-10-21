public class Dvd implements IMedia
{
    private void visualiser() {
        System.out.println("regardant dvd");
    }
    @Override
    public void read() {
       this.visualiser();
    }
}
