public class Mp3 implements IMedia{
    public Mp3(){}
    private void ecouter() {
        System.out.println("ecoutant mp3");
    };

    @Override
    public void read() {
        this.ecouter();

    }
}
