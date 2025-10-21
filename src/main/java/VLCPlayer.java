public class VLCPlayer implements ILecteurMultimedia{
    public void play(IMedia media){
        media.read();
        System.out.println("Playing music");
    }
}
