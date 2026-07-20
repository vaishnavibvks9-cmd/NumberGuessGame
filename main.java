import java.util.Scanner;
public class main {
    public static void main(String args[]){
        int myNum=(int)(Math.random()*101);
        Scanner o=new Scanner(System.in);
        System.out.println("Enter 0-100 for guess.\nEnter negative number for quiting.");
        System.out.println("Enter your number:");
        int guess=0;

        do{
             guess=o.nextInt();
            if(guess>=0){
                if(myNum==guess){
                    System.out.println("Wowwww...you cracked it!!");
                    break;
                }else if(myNum>guess){
                    System.out.println("The number is much Larger.");
                }else{
                    System.out.println("The number can be smaller");
                }
            }else{
                System.out.println("The actual unmber is "+myNum +". Try Again Later.");
                break;
            }
        }while(guess>=0);
    }
}
