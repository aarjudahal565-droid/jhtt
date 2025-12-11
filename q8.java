
/**
 * Write a description of class q8 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q8

{
    public static void main (String[] args)
    {
        //single dimension array
        double[] numbers ={12,45,23,35,95,84,37,28};
        System.out.println("Displaying all the elements in this single dimension array:");
        for (int i=0; i<=7;i++){
          System.out.println("index" + i + ": " + numbers[i]); 
          
        }
        //Two dimension array
        double[][] number={{23,56,65,12},{45,87,90,48}};
        System.out.println("\nDisplaying all elements in 2d array");
        for(int i=0;i<=1;i++){
            for(int j=0; j<=3; j++){
                System.out.println("index["+i+"]"+"{"+ j+"]"+ number[i][j]);
            }
        }
            }
    }
