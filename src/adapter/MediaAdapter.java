package adapter;


public class MediaAdapter implements MediaPlayer {

    // хранит объект старого проигрывателя (Adaptee)
    private final AdvancedMediaPlayer advancedPlayer;

    public MediaAdapter() {
        this.advancedPlayer = new AdvancedMediaPlayer();
    }

    @Override
    public void play(String type, String fileName) {
        if ("vlc".equalsIgnoreCase(type)) {
            advancedPlayer.playVlc(fileName);
        } else if ("mp4".equalsIgnoreCase(type)) {
            advancedPlayer.playMp4(fileName);
        } else {
            System.out.println("Adapter: unsupported format: " + type);
        }
    }
}
