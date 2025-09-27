package adapter;


public class AudioPlayer implements MediaPlayer {

    @Override
    public void play(String type, String fileName) {
        if ("mp3".equalsIgnoreCase(type)) {
            System.out.println("Playing mp3: " + fileName);
            return;
        }


        MediaAdapter adapter = new MediaAdapter();
        adapter.play(type, fileName);
    }
}
