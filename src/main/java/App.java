public class App {
    public static void main(String[] args) {
        Pdf doc = new Pdf();
        Mp3 music = new Mp3();
        LecteurMultimedia lec = new LecteurMultimedia();
        lec.play(music);
        lec.play(new Pdf());

    }
}
