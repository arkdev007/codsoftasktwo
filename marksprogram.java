import java.util.*;
class marksprogram
{
    void main()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter marks(out of 100) in the following subjects");
        String arr[]={"English language","English literature","Mathematics","Physics","Chemistry","Biology","History","Geography","third language"};
        double ar[]=new double[arr.length];
        double sum=0.0;
        for(int i=0;i<ar.length;i++)
        {
            System.out.print("Enter marks in "+arr[i]+"=");
            ar[i]=sc.nextDouble();
            System.out.println();
            sum=sum+ar[i];
        }
        double average=sum/arr.length;
        if(average>=95)
        System.out.println("Grade= A+");
        else if(average>=90)
        System.out.println("Grade =A");
        else if(average>=85)
        System.out.println("Grade =B+");
        else if(average>=80)
        System.out.println("Grade=C+");
        else if(average>=75)
        System.out.println("Grade = C");
        else if(average>=70)
        System.out.println("Grade=D+");
        else if(average>=65)
        System.out.println("Grade=D");
        else if(average>=60)
        System.out.println("Grade=E");
        else 
        System.out.println("Grade=F");
        System.out.println("total marks ="+sum);
        System.out.println("Average % = " + String.format("%.2f", average) + "%");

    }
}