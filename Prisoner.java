class Camera {
    public void play() {
        System.out.println("Camera is playing.");
    }
}

public class Prisoner {
    public String  name;
    public double height;
    public int setence;

    public void think(){
        System.out.println("I'll have my revenge.");
    }

    public static void main(String [] args){
        Prisoner bubba = new Prisoner();
        Prisoner twitch = new Prisoner();
        System.out.println(bubba);  //prisontest.Prisoner@15db9742
        System.out.println(twitch);  //prisontest.Prisoner@6d06d69c

        System.out.println(bubba == twitch); //false

        Camera remote1 = new Camera();
        Camera remote2 = new Camera();
        
        remote1.play();
        remote2.play();

    }
}
