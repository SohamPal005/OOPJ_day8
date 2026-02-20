import java.util.Scanner;
public class StringDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a name: ");
        String name = sc.next();
        sc.nextLine();
        String newname = changeCase(name);
        System.out.println("The string after changing the case is " + newname);
        System.out.println("The string after reversing is: " + reverseString(name));
        System.out.print("Enter second name for comparison: ");
        String name2 = sc.next();
        sc.nextLine();
        int ascii = compare(name, name2);
        System.out.println("The difference between ASCII value is " + ascii);
        System.out.print("Enter the string to be inserted: ");
        String insertStr = sc.nextLine();
        String res = addString(name, " " + insertStr);
        System.out.println("Result after insertion: " + res);
        System.out.print("Enter a string: ");
        name = sc.nextLine();
        upperLower(name);
        System.out.print("Enter a string: ");
        name = sc.nextLine();
        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);
        sc.nextLine();
        int pos = findChar(name, ch);
        if (pos != -1)
            System.out.println("Position of entered character: " + (pos + 1));
        else
            System.out.println("Entered character is not present");
        System.out.print("Enter a string: ");
        name = sc.nextLine();
        palindrome(name);
        System.out.print("Enter a string: ");
        name = sc.nextLine();
        vowels(name);
    }


    static String changeCase(String str)
    {
        String result = null;
        result = str.toUpperCase();
        return result;
    }

    static String reverseString(String str)
    {
        String result = null;
        StringBuffer sb = new StringBuffer(str);
        result = sb.reverse().toString();
        return result;
    }

    static int compare(String str1, String str2)
    {
        return str2.charAt(0) - str1.charAt(0);
    }

    static String addString(String str1, String str2)
    {
        String result = null;
        result = str1 + str2;
        return result;
    }

    static int findChar(String str, char key){
        int i;
        for(i = 0; i < str.length(); i++){
            if(str.charAt(i) == key)
                return i;
        }
        return -1; // not found
    }

    static void upperLower(String str){
        System.out.println("Upper case: " + str.toUpperCase());
        System.out.println("Lower case: " + str.toLowerCase());
    }

    static void palindrome(String str) {
        String rev = reverseString(str);
        if (str.equalsIgnoreCase(rev))
            System.out.println(str + " is a palindrome");
        else
            System.out.println(str + " is not a palindrome");
    }

    static void vowels(String str){
        int vowels = 0;
        int consonants = 0;
        int words = 0;
        str = str.toLowerCase();
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                vowels++;
            } else if (c >= 'a' && c <= 'z') {
                consonants++;
            } else if (c == ' '){
                words++;
            }
        }
        System.out.println("No. of words: " + (words + 1));
        System.out.println("No. of vowels: " + vowels);
        System.out.println("No. of consonants: " + consonants);
    }
}