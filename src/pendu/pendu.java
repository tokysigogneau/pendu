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
		
		//This list will contains the letters used that don't figure in the goalWord
		//we only have 10 tries so we don't need more content than that
		String [] usedLetters = new String [10];
		int usedLettersCounter = 0;

		
		//Convert to underscore for display
		String [] underscoreWord = ConvertWord(gameWord);
		
		int foundLettersCount = 0;
		int gameTurns = 0;
		
		// We have 2 conditions to end the game
		while (foundLettersCount < underscoreWord.length && gameTurns < 10 ) {
			
			System.out.println(Arrays.toString(underscoreWord));
			System.out.println("Lettres déjà utilisés : ");
			displayUsedLetters(usedLetters, usedLettersCounter);
			System.out.println("Choisissez une lettre pour deviner le mot");

			String userAnswer = ask_user.nextLine();

			//We only ask one character to the user
			if (userAnswer.length() > 1) {
				
				gameTurns ++;
				System.out.println("Vous devez choisir une seule lettre, vous perdez un point !");
				System.out.println("Nombre de tentatives restantes : " + (10 - gameTurns));
			}
			else { // if we have one character, we can compare with our content
				
				//we get a String from the function so we will need to convert it to an Array again after
				String underscoreWordString = checkLetter(userAnswer, goalWord, underscoreWord, foundLettersCount);
				String [] underscoreWordArray = underscoreWordString.split("");
				//i use this comparator similar to a boolean if empty then it's false, else it's true
				if (underscoreWordString == "") {
					gameTurns ++;
					
					//this part adds the used letter to the list when it's not among the goalWord
					usedLetters[gameTurns-1] = userAnswer;
					usedLettersCounter ++;
				} else {
					System.out.println("Bien joué !");
				}
				

				//number of words found
				foundLettersCount = CheckLettersCount(underscoreWord);
				
				System.out.println();
				System.out.println("Vous avez trouvé " + foundLettersCount + " lettres");
				System.out.println();
				System.out.println("Nombre de tentatives restantes : " + (10 - gameTurns));
				System.out.println("-------------------------------------------");
				
				//Check if the game is finished, then congrats !
				if (foundLettersCount == goalWord.length) {
					System.out.println("Félicitation vous avez trouvé le mot: "+gameWord);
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
	public static String checkLetter(String userLetter, String [] goalWord,String [] underscoreWord, int foundLetters ) {
		
		int lettersFound = 0;
		for (int i = 0; i < goalWord.length; i++) {
			
			//Comparator and ignore upper/lower case
			if (goalWord[i].equalsIgnoreCase(userLetter)) {
				
				// i update the value when the answer is correct
				underscoreWord[i] = userLetter;
				lettersFound ++;
				
			}
		}
		
		if (lettersFound != 0) {
			String resultCheck = Arrays.toString(underscoreWord);
			return resultCheck;
		} else {
			return "";
		}
		

	}
	
	public static void  displayUsedLetters(String [] usedLetters, int usedLettersCounter) {
		for (int i = 0; i < usedLettersCounter; i ++) {
			//Print the elements on the same line with print()
			//i added a space for easier readability on the console
			System.out.print(usedLetters[i] + " "); 

		}
		System.out.println(); // i need to put this or it will continue on the same line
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
