import java.util.Scanner;

public class coin{
    public static void main(String[] args) {
        String name;
        int head = 0;
        int tail = 0;
        Scanner scan = new Scanner(System.in);
        System.out.println("Who are you?");
        name = scan.next();
        System.out.println("Hello, " + name + "!");

        System.out.println("Tossing a coin...");

        for(int i=0; i<3; i++){
            int bool = (int)(Math.random()*2);
            if(bool == 0){
                System.out.println("Round " + (i+1) + ": Heads");
                head++;
            } else {
                System.out.println("Round " + (i+1) + ": Tails");
                tail++;
            }
        }
        System.out.println("Heads: " + head + ", Tails: " + tail);

        if(head > tail){
            System.out.println(name + " won");
        } else {
            System.out.println(name + " lost");
        }
    }
}