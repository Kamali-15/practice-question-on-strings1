import java.util.Scanner;

public class Main{
    
    public static int countSubstring(String text, String sub){

        int count = 0;
        int index = 0;

        while ((index = text.indexOf(sub, index)) != -1){
            count++;
            index = index + 1;
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the Main string: ");
        String text = sc.nextLine();

        System.out.print("Enter the substring: ");
        String sub = sc.nextLine();

        System.out.println(countSubstring(text, sub));
    }
}