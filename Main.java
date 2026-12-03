import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // 1.Write a program to find all of the longest word in a given dictionary.
        //Example:
        //{ "cat", "dog", "red", "is", "am" } Expected Output:
        //"cat", "dog", "red"

        String[] words = {"cat", "dog", "red", "is", "am"};

        String longestWord = words[0];
        for (int i = 1; i < words.length; i++) {
            if (words[i].length() > longestWord.length()) {
                longestWord = words[i];
            }
        }

        List<String> longestWords = new ArrayList<>();
        for (String word : words) {
            if (word.length() == longestWord.length()) {
                longestWords.add(word);
            }
        }

        System.out.println(longestWords);

        // 2. Write a program that displays the number of occurrences of an element in the array.
        //Original Array:
        //[1,1,1,3,3,5]
        //Sample Output:
        //3 occurs 2 times
        //1 occurs 3 times
        //9 occurs 0 time

        int[] numbers = {1, 1, 1, 3, 3, 5};

        while (true) {
            System.out.print("Enter the number to get its occurrences or -1 to stop: ");
            int numToCheck = in.nextInt();

            if (numToCheck == -1) {
                break;
            }

            int count = 0;
            for (int num : numbers) {
                if (num == numToCheck) {
                    count++;
                }
            }

            if (count == 1) {
                System.out.println(numToCheck + " occurs " + count + " time");
            } else {
                System.out.println(numToCheck + " occurs " + count + " times");
            }
        }

        // 3.Write a program to find the k largest elements in a given array. Elements in the array can be in any order.
        //Original Array:
        //[1, 4, 17, 7, 25, 3, 100] Expected Output:
        //3 largest elements of the said array are:
        //100 25 17

        int[] arr = {1, 4, 17, 7, 25, 3, 100};

        sort(arr);

        System.out.print("Enter the value of k (to get k largest elements): ");
        int k = in.nextInt();

        if (k > arr.length) {
            System.out.println("k must be less than or equal to " + arr.length);
            System.out.println("You entered: " + k);
        } else {
            System.out.println("3 largest elements of the said array are:");

            for (int i = arr.length - 1; i >= arr.length - k; i--) {
                System.out.print(arr[i] + " ");
            }

            System.out.println();
        }

        // 4. Create a method to reverse an array of integers. Implement the method without creating a new array.
        //Original Array:
        //[5,4,3,2,1] Expected Output:
        //Reversed Array:
        //1 2 3 4 5

        int[] arrToReverse = {5, 4, 3, 2, 1};

        reverse(arrToReverse);

        System.out.println("Reversed array: " + Arrays.toString(arrToReverse));

        // 5. Write a menu driven Java program with following option:
        //1. Accept elements of an array
        //2. Display elements of an array
        //3. Search the element within array
        //4. Sort the array 5. To Stop the size of the array should be entered by the user.

        System.out.print("Enter the size of the array: ");
        int size = in.nextInt();

        int[] array = new int[size];

        boolean keepRunning = true;
        do {
            System.out.println("1. Accept elements of an array");
            System.out.println("2. Display elements of an array");
            System.out.println("3. Search the element within array");
            System.out.println("4. Sort the array");
            System.out.println("5. To Stop");

            System.out.print("Enter your choice: ");

            int choice = in.nextInt();

            switch (choice) {
                case 1:
                    for (int i = 0; i < size; i++) {
                        System.out.print("Enter number #" + (i + 1) + ": ");
                        int num = in.nextInt();
                        array[i] = num;
                    }
                    break;
                case 2:
                    System.out.println(Arrays.toString(array));
                    break;
                case 3:
                    System.out.print("Enter the number you want to search for: ");
                    int numToSearch = in.nextInt();

                    boolean found = false;
                    for (int num : array) {
                        if (num == numToSearch) {
                            found = true;
                            break;
                        }
                    }

                    if (found) {
                        System.out.println("found");
                    } else {
                        System.out.println("not found");
                    }

                    break;
                case 4:
                    sort(arr);
                    break;
                case 5:
                    keepRunning = false;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        } while (keepRunning);

        // 6. Create a method that generates a random number within a given range. Allow the user to specify the range and call the method to display random numbers.
        //Hint: use Random class
        //Sample Output:
        //Enter the minimum value of the range: 10
        //Enter the maximum value of the range: 100
        //Enter the number of random numbers to generate: 5 Random numbers within the specified range:
        //71 - 98 - 96 - 71 - 71

        System.out.print("Enter the minimum value of the range: ");
        int minValue = in.nextInt();

        System.out.print("Enter the maximum value of the range: ");
        int maxValue = in.nextInt();

        System.out.print("Enter the number of random numbers to generate: ");
        int sizeToGenerate = in.nextInt();

        System.out.println("Random numbers within the specified range:");

        for (int i = 0; i < sizeToGenerate; i++) {
            int randomNumber = generateRandomNumber(minValue, maxValue);

            if (i < sizeToGenerate - 1) {
                System.out.print(randomNumber + " - ");
            } else {
                System.out.print(randomNumber);
            }
        }

        System.out.println();

        // 7. Write a program that checks the strength of a password. Create a method that evaluates a password based on criteria like length, inclusion of special characters, and uppercase/lowercase letters.
        //- We have three methods: checkLength, checkSpecialCharacters, and checkUpperCaseLowerCase, each of which assigns a score based on specific criteria.
        //- The totalScore is calculated by adding the scores from these methods.
        //- Classify the password as strong (8 or more), moderately strong (5 or more), or weak based on the totalScore. - The criteria for scoring:
        //• Length: 0-5 characters (0 points), 6-7 characters (2 points), 8 or more characters (3 points).
        //• Special characters: Absence (0 points), Presence (2 points).
        //• Uppercase and lowercase letters: Absence of both (0 points), presence of both (3 points).
        //Example:
        //Enter a password: 3456 Expected Output:
        //Password is weak.

        System.out.print("Enter a password: ");
        String password = in.next();

        checkPassword(password);

        // 8. Create a method that generates the Fibonacci sequence up to a specified number of terms.
        //Hint: The Fibonacci sequence is a mathematical sequence of numbers that starts with 0 and 1, and each subsequent number in the sequence is the sum of the two preceding ones.
        //Example:
        //Enter the number of Fibonacci terms to generate: 10 Expected Output:
        //Fibonacci sequence with 10 terms:
        //0 1 1 2 3 5 8 13 21 34

        System.out.print("Enter the number of Fibonacci terms to generate: ");
        int terms = in.nextInt();

        System.out.println("Fibonacci sequence with 10 terms:");
        System.out.println(fibonacci(terms));
    }

    public static void reverse(int[] arr) {
        for (int i = 0; i < arr.length / 2; i++) {
            int temp = arr[i];
            arr[i] = arr[arr.length - i - 1];
            arr[arr.length - i - 1] = temp;
        }
    }

    public static int generateRandomNumber(int start, int end) {
        Random random = new Random();

        return random.nextInt(start, end + 1);
    }

    public static int checkLength(String password) {
        if (password.length() <= 5) {
            return 0;
        } else if (password.length() <= 7) {
            return 2;
        } else {
            return 3;
        }
    }

    public static int checkSpecialCharacters(String password) {
        for (char c : password.toCharArray()) {
            if (!Character.isLetterOrDigit(c)) { // if the character is not letter nor digit, i assume it is special
                return 2;
            }
        }
        return 0;
    }

    public static int checkUpperCaseLowerCase(String password) {
        boolean containsLowerCase = false;
        boolean containsUpperCase = false;
        for (char c : password.toCharArray()) {
            if (Character.isLowerCase(c)) {
                containsLowerCase = true;
            } else if (Character.isUpperCase(c)) {
                containsUpperCase = true;
            }
        }

        if (containsLowerCase && containsUpperCase) {
            return 3;
        } else {
            return 0;
        }
    }

    public static void checkPassword(String password) {
        int totalPoints = checkLength(password) + checkSpecialCharacters(password) + checkUpperCaseLowerCase(password);

        String classification;
        if (totalPoints >= 8) {
            classification = "strong";
        } else if (totalPoints >= 5) {
            classification = "moderately strong";
        } else {
            classification = "weak";
        }

        System.out.println("Your password is " + classification + ".");
    }

    public static List<Integer> fibonacci(int terms) {
        List<Integer> result = new ArrayList<>();

        if (terms >= 1) {
            result.add(0);
        }

        if (terms >= 2) {
            result.add(1);
        }

        for (int i = 2; i < terms; i++) {
            result.add(result.get(i - 2) + result.get(i - 1));
        }

        return result;
    }

    // bubble sort
    public static void sort(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
}
