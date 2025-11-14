import java.util.ArrayList;
import java.util.Scanner;

//Create a helper class that wraps a method that you need
    //Define a method with a return to make it easy to access that data from the main class
        //Instantiate a scanner object
        //Initialize a variable to store user input and assign it the return of the scanner object's nextLine method
        //Instantiate an Dynamic List (Project specific)
        //Store the seperate parts of the user input in a string array by using the input variable's .split method
        //Loop through parts with a temporary string variable
            //for each instance of the loop, reassign the temporary variable with a pointer to a new string object which is a trimmed version of temporary variable
            //Use the parseInt static method of the final class Integer to return an Int Primitive and append that to scores using the add() method of the ArrayList class.


class IOHelper {

    public static Scanner scanner = new Scanner(System.in);

    static ArrayList<Integer> getScores() {
        ArrayList<Integer> scores = new ArrayList<>();
        String input = "";

        while (input.isBlank()) {
            input = IOHelper.scanner.nextLine();
            if (input == "") {
                System.out.println("No input entered ");
            }
        }
        String[] parts = input.split(",");
        for (String part : parts) {
            part = part.trim();
            scores.add(Integer.parseInt(part));
        }
        return scores;
    }
    
    static void getIndex(ArrayList<Integer> search, ArrayList<Integer> data) {
        ArrayList<Integer> indicies = new ArrayList<>();
        for (Integer i : search)
        {
            if (data.contains(i)) {
                System.out.println("Index of " + i + " is " + data.indexOf(i));
            } else {
                System.out.println(i + " is not found");
            }
        }
    }

    static void getValue(ArrayList<Integer> searchIndex, ArrayList<Integer> data) {
        ArrayList<Integer> values = new ArrayList<>();
        for (Integer i : searchIndex)
        {
            if (i >= 0 && i < data.size()) {
                System.out.println("The value at " + i + " is " + data.get(i));
            } else {
                System.out.println("Index " + i + " is not found");
            }
        }
    }
}

//Create the Main class
//Instantiate an object of the helper class
//Instantiate an object of the return type and assign it the value of the method of the instantiated object

public class Main {
    public static void main(String[] args) {

        System.out.println("Enter initial numbers, seperated by commas: ");
        ArrayList<Integer> score = IOHelper.getScores();
        System.out.println("List so far: " + score);

        System.out.println("Enter numbers to add to end, seperated by commas: ");
        ArrayList<Integer> lastScores = IOHelper.getScores();
        score.addAll(score.size(), lastScores);
        System.out.println("Updated list: " + score);

        System.out.println("Enter numbers to check the indicies of: ");
        ArrayList<Integer> search = IOHelper.getScores();
        IOHelper.getIndex(search, score);

        System.out.println("Enter indicies to get the values of: ");
        ArrayList<Integer> searchIndex = IOHelper.getScores();
        IOHelper.getValue(searchIndex, score);
    }
}