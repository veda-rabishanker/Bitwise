import java.util.Random;
import java.util.Scanner;

class Bitwise{
	static int correctAnswer = 0;
	static String chosenOperator = "";
	static int randomNumber1 = 0;
	static int randomNumber2 = 0;
	static String[] equation = new String[5];
	static int whichToRemove = 0;
	static int userAnswer = 0;
	static String userAnswerAsString = "";


	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Fill in the blanks! (enter q to quit)");
		System.out.println();

		while(!userAnswerAsString.equals("q")){
			calcCorrectAnswer();
			printEquation();
			System.out.print("> ");
			userAnswerAsString = sc.nextLine();

			if(userAnswerAsString.equals("q")){
				System.out.print("quitters never go anywhere - andrew tate");
				System.exit(0);
			}

			try{
				if(whichToRemove != 1){
					userAnswer = Integer.parseInt(userAnswerAsString);
				}
			}
			catch(NumberFormatException e){
				System.out.println("stop trying to break my code");
				System.exit(0);
			}

			if(whichToRemove == 1){
				if(!userAnswerAsString.equals("|") && !userAnswerAsString.equals("<<") && !userAnswerAsString.equals("^") && !userAnswerAsString.equals("&")){
					System.out.println("stop trying to break my code");
					System.exit(0);
				}
			}
	
			if(isUserCorrect()){
				System.out.println("That's right!");
			}else{
				System.out.println("That's wrong. The correct answer is " + equation[whichToRemove]);
			}
		}
	}




	/*
		precondition: equation, randomNumber1, randomNumber2, chosenOperator, correctAnswer, whichToRemove should all be declared
		sets each part of the equation into array equation to then be chosen at random to be left blank otherwise print the equation as usual
		postcondition : equation array has been set with new values according to the equation created

	*/
	public static void printEquation(){
		equation[0] = "" + randomNumber1;
		equation[1] = chosenOperator;
		equation[2] = "" + randomNumber2;
		equation[3] = "= ";
		equation[4] = "" + correctAnswer;
		whichToRemove = (int) (Math.random() *5);
		while(whichToRemove == 3){
			whichToRemove = (int) (Math.random() *5);
		}

		for(int i = 0; i < equation.length; i++){
			if(whichToRemove == i){
				System.out.print(" __ ");
			}
			else{
				System.out.print(" " + equation[i] + " ");
			}
		}
		System.out.println();
	}
	/*
		precondition: randomNumber1, randomNumber2, chosenOperator, correctAnswer should all be declared
		calculates the correct answer according to the random numbers chosen as well as random operator to create equation
		postcondition : randomNumber 1, randomNumber2, chosenOperator, and correctAnswer have been given new values accordingly
	*/

	public static void calcCorrectAnswer(){
		int whichOperator = (int) (Math.random() * 4);
		String[] typesOfOperators = {"|", "&", "<<", "^"};
		chosenOperator = typesOfOperators[whichOperator];

		randomNumber1 = (int) (Math.random() * 11);
		randomNumber2 = (int) (Math.random() * 11);

		if(chosenOperator.equals("|")){
			correctAnswer = randomNumber1 | randomNumber2;
		}else if(chosenOperator.equals("&")){
			correctAnswer = randomNumber1 & randomNumber2;
		}else if(chosenOperator.equals("<<")){
			correctAnswer = randomNumber1 << randomNumber2;
		}else{
			correctAnswer = randomNumber1 ^ randomNumber2;
		}
	}

	/*
		precondition: chosenOperator, userAnswer, randomNumber2 & correctAnswer must be declared
		calculates the answer created with userAnswer for the first number with the rest of the equation to find either java answer or user created answer is correct
		postcondition : returns true if the correct answer is equivelent to the user created answer, false if it doesn't equal the correctAnswer
	*/
	public static boolean checkFirstNumber(){
		if(chosenOperator.equals("|")){
			if((userAnswer | randomNumber2) == correctAnswer){
				return true;
			}
		}else if(chosenOperator.equals("&")){
			if((userAnswer & randomNumber2) == correctAnswer){
				return true;
			}
		}else if(chosenOperator.equals("<<")){
			if((userAnswer << randomNumber2) == correctAnswer){
				return true;
			}
		}else{
			if((userAnswer ^ randomNumber2) == correctAnswer){
				return true;
			}
		}
		return false;
	}

	/*
		precondition: randomNumber1, userAnswerAsString, randomNumber2 & correctAnswer must be declared
		calculates the answer created with userAnswer for the chosen operator with the rest of the equation to find either java answer or user created answer is correct
		postcondition : returns true if the correct answer is equivelent to the user created answer, false if it doesn't equal the correctAnswer
	*/
	public static boolean checkChosenOperator(){
		if(userAnswerAsString.equals("|")){
			if((randomNumber1 | randomNumber2) == correctAnswer){
				return true;
			}
		}else if(userAnswerAsString.equals("&")){
			if((randomNumber1 & randomNumber2) == correctAnswer){
				return true;
			}
		}else if(userAnswerAsString.equals("<<")){
			if((randomNumber1 << randomNumber2) == correctAnswer){
				return true;
			}
		}else{
			if((userAnswer ^ randomNumber2) == correctAnswer){
				return true;
			}
		}
		return false;
	}

	/*
		precondition: randomNumber1, userAnswer, chosenOperator & correctAnswer must be declared
		calculates the answer created with userAnswer for the second number with the rest of the equation to find either java answer or user created answer is correct
		postcondition : returns true if the correct answer is equivelent to the user created answer, false if it doesn't equal the correctAnswer
	*/
	public static boolean checkSecondNumber(){
		if(chosenOperator.equals("|")){
			if((randomNumber1 | userAnswer) == correctAnswer){
				return true;
			}
		}else if(chosenOperator.equals("&")){
			if((randomNumber1 & userAnswer) == correctAnswer){
				return true;
			}
		}else if(chosenOperator.equals("<<")){
			if((randomNumber1 << userAnswer) == correctAnswer){
				return true;
			}
		}else{
			if((randomNumber1 ^ userAnswer) == correctAnswer){
				return true;
			}
		}
		return false;
	}

	/*
		precondition: userAnswer & correctAnswer must be declared
		checks the usersAnswer with the correctAnswer
		postcondition : returns true if usersAnswer is equivelant to correctAnswer
	*/
	public static boolean checkResult(){
		if(userAnswer == correctAnswer){
			return true;
		}
		return false;
	}

	/*
		precondition: whichToRemove must be declared
		checks the usersAnswer with the correctAnswer
		postcondition : returns true if usersAnswer is equivelant to correctAnswer
	*/
	public static boolean isUserCorrect(){
		if(whichToRemove == 0){
			return checkFirstNumber();
		}else if(whichToRemove == 1){
			return checkChosenOperator();
		}else if(whichToRemove == 2){
			return checkSecondNumber();
		}else if(whichToRemove == 4){
			return checkResult();
		}
		return false;
	}


}