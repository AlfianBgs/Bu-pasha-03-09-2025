public class PrisonTest {
    public static void main(String[] args) {
        Prisoner bubba = new Prisoner();
        Prisoner twitch = new Prisoner();
        System.out.println(bubba); //prisontest.Prisoner@15db9742
        System.out.println(twitch); //prisontest.Prisoner@6d06d69c

        System.out.println(bubba == twitch);
    }
}