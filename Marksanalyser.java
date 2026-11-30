public class Marksanalyser
{
    public static void main(String args[])
    {
        int[] a={1,2,3,4,5,6,7,8,9,10};
        int total=0;
        double average;
        int max=a[0];
        int min=a[0];
        for(int i=1;i<a.length;i++)
        {
            if(a[i]>max)
            max=a[i];
            else 
            min=a[i];
    total =total+a[i];
        }
        average=total/a.length;
        System.out.println("Min="+min);
        System.out.println("Max="+max);
        System.out.println("Total="+total);
        System.out.println("Average="+average);
    }
}