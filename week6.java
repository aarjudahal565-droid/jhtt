
/**
 * Write a description of class week6 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class week6
{
    public static void main (String[] args)
    {
        //Storing age of 5 students
        int [] age={20,19,18,21,18};
        System.out.println(age);
        //for-loop
        for(int i=0; i<=4; i++)
        {
            System.out.print(age[i]);
        }
        String [] module={ "IS","networking","cybersecurity","programming"};
        String [] name={ "Aarju Dahal","Stuti Khatiwada","Unisha Thapaliya","Aastha Raut","Shaina Dangol"};
        //for-loop
        for(int i=0; i<=4; i++)
        {
            System.out.println(name[i]);
            System.out.println("Length="+ age.length);
        }
        
        
        
        
        
    }

}