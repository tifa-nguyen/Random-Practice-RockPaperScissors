package practiceClass;
import java.util.Scanner;

public class practice {
	public static void main(String[] args) {
	
	Scanner input = new Scanner(System.in);
	int player = -1;
	
	
	System.out.println("Enter a number between 0-2: ");
	player = input.nextInt();
	
	int comp = (int) (Math.random()*3);
	
	if(player == 0) {
		if(comp == 0){
			System.out.println("You chose scissors. The computer chose scissors. It's a tie!");
		}
		if(comp == 1) {
			System.out.println("You chose scissors. The computer chose rock. You lose!");
		}
		if(comp == 2) {
			System.out.println("You chose scissors. The computer chose paper. You win!");
		}

	input.close();

	}
}