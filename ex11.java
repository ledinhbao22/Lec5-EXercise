
package Lec5;
import java.util.Random;
import java.util.Scanner;
public class ex11 {
    public static void main(String[] args) {
        Scanner keyboard= new Scanner(System.in);
        Random rand=new Random();
        int d1,d2;
        int a=0;
        do {
            
            ++a;
            
           
           d1= rand.nextInt(6-1+1)+1;
           d2= rand.nextInt(6-1+1)+1;
           System.out.println("ROLL "+ a  +": "+ d1 +" and "+ d2);
        } while (d1!=d2);
                    System.out.println("Your roll double after "+ a +" tried");

        
        
    }
    }

