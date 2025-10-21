public class WindowsPlayer implements ILecteurMultimedia{
    public void play(IMedia media){
        media.read();
        System.out.println("High quality music");
    }
}
