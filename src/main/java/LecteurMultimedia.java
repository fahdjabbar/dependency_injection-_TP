public class LecteurMultimedia implements ILecteurMultimedia {
    @Override
    public void play(IMedia media){
        media.read();
    }


}
