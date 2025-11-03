package pendu;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class pendu {

	public static void main(String[] args) {
		
		Scanner ask_user = new Scanner(System.in);
		System.out.println("Bienvenue au jeu du pendu !");
		String [] wordList = {"toto", "bonjour", "manger", "neuf", "ninja"};

		String gameWord = ChoseWord(wordList);
		
		
		//i convert the word to an array and will be used to compare the characters
		String [] goalWord  = gameWord.split("");

		
		//Convert to underscore for display
		String [] underscoreWord = ConvertWord(gameWord);
		
		int foundLetters = 0;
		int gameTurns = 0;
		// We have 2 conditions to end the game
		while (foundLetters < underscoreWord.length && gameTurns < 10 ) {
			
			System.out.println(Arrays.toString(underscoreWord));
			System.out.println("Choisissez une lettre pour deviner le mot");

			String userAnswer = ask_user.nextLine();

			//We only ask one character to the user
			if (userAnswer.length() > 1) {
				System.out.println("Vous devez choisir une seule lettre");
			}
			else {
				underscoreWord = CheckLetter(userAnswer, goalWord, underscoreWord, foundLetters);
				gameTurns ++;
				foundLetters = CheckLettersCount(underscoreWord);
				
				System.out.println();
				System.out.println("Vous avez trouvé " + foundLetters + " lettres");
				System.out.println();
				System.out.println("Nombre de tentatives restantes : " + (10 - gameTurns));
				System.out.println("-------------------------------------------");
				
				//Check if the game is finished, then congrats !
				if (foundLetters == goalWord.length) {
					System.out.println("Félicitation vous avez trouvé le mot: ' "+gameWord);
					break;
				}
			}
		}
		if (gameTurns == 10) {
			System.out.println("Game over"); // user ran out of tries
		}
		ask_user.close();
	}
	
	// this function create a new array with only _ inside and 
	//contains the same number of element than the goal word
	public static String[] ConvertWord(String word) {

		String [] hiddenWord  = new String [word.length()];
		for (int i = 0; i < word.length(); i++) {
			hiddenWord[i] = "_";
		}
		//System.out.println(Arrays.toString(hiddenWord));
		
		return hiddenWord;
	}
	
	//this functions chose a word randomly from a given list
	public static String ChoseWord(String [] list) {
		
		//get a random index for the array to then select a word in the table
		Random randomIndex = new Random();
		int randomNumber = randomIndex.nextInt(list.length);
		String randomWord = list[randomNumber];
		
		return (randomWord);		
		
	}
	
	// This method checks if the word is found inside the goal word
	public static String [] CheckLetter(String userLetter, String [] goalWord,String [] underscoreWord, int foundLetters ) {
		
		for (int i = 0; i < goalWord.length; i++) {
			
			//Comparator and ignore upper/lower case
			if (goalWord[i].equalsIgnoreCase(userLetter)) {
				
				// i update the value when the answer is correct
				underscoreWord[i] = userLetter;
				
			}
		}
		
		return underscoreWord;
	}
	
	// this method counts the number of letters found in the word 
	public static int CheckLettersCount(String[] word) {
		int counter = 0;
		
		for (int i = 0; i < word.length; i++) {
			if (word[i] == "_"){
					
			}
			else {
				counter ++;
			}
		}
		return counter; // this is the number of words found
	}


}
