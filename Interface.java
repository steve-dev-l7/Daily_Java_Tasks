package steve_dev.com;

interface Playable{
	public void play();

}


class Video implements Playable{
	public void play(){
        System.out.println("Video playing");
    }

}

class Audio implements Playable{
	public void play(){
        System.out.println("Audio playing");
    }
}

public class Interface {

    public static void main(String[] args) {

        Video video = new Video();
        Audio audio = new Audio();

        audio.play();
        video.play();


    }


}
