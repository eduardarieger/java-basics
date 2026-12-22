public class BottlesSong {
    public static void main(String[] args) {
        // Letra da canção "10 green bottles"
        int bottles = 10;
        String word = "bottles";

        while(bottles > 0) {
            if(bottles == 1) {
                word = "bottle";
            }
            System.out.println(bottles + " green " + word + " hanging on the wall");
            System.out.println(bottles + " green " + word + " hanging on the wall");
            System.out.println("And if one green bottle should accidentally fall");
            bottles = bottles - 1;
            if(bottles > 0) {
                if(bottles == 1) {
                    word = "bottle";
                }
                System.out.println("There'll be " + bottles + " green " + word + " hanging on the wall.\n");
            } else {
                System.out.println("There'll be no green bottles hanging on the wall.\n");
            }
        }
    }
}
