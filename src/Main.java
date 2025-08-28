import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank(150);
        bank.checkBalance();
        try{
        System.out.println("Enter amount : ");
        bank.cashOut(sc.nextInt());}
        catch(InputMismatchException e){
            System.out.println("Invalid input.Please try again and enter integer.");
            sc.nextLine();
        }
        sc.close();
    }
}
