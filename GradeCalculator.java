import java.util.Scanner;
public class GradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your Name");
        String name = scanner.nextLine();
        System.out.print("Enter your Math score: ");
        int mathscore = scanner.nextInt();
        System.out.print("Enter your English score: ");
        int englishscore = scanner.nextInt();
        System.out.print("Enter your Science score: ");
        int sciencescore = scanner.nextInt();
        System.out.println("Grade report for " + name);
        System.out.println("-----------------------");
        System.out.println("Math score:" + mathscore);
        System.out.println("English Score: " + englishscore);
        System.out.println("Science Score: " + sciencescore);
        int total = mathscore + englishscore + sciencescore;
        double average = total / 3.0;
        System.out.println("Average Score: " + average);
        if (average >= 90){
            System.out.println("Grade: A");
        } else if (average >=80){
            System.out.println("Grade: B");
        } else if (average >=70){
            System.out.println("Grade: C");
        } else if (average < 70){
            System.out.println("Grade: D");
        }
        scanner.close();    
        }
        }