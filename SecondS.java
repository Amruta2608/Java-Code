public class SecondS {
   public static void main(String[] args)
   {
       int[] a= {7,9,11,2,3,4};
       int maxIndex=0;
       int maxElement=0;
       for(int i=0;i<a.length;i++)
       {
           if(a[i]>=a[maxIndex])
           {
               maxIndex=i;

           }
           maxElement=a[maxIndex];

       }

       int minIndex=0;
       int minElement=0;
       for(int i=0;i<a.length;i++) {
           if (a[i]<=a[minIndex])
           {
               minIndex = i;
           }
          minElement=a[minIndex];
       }
       a[minIndex]=a[maxIndex]+1;
       int secondMin=a[0];
       for(int i=0;i<a.length;i++) {
           if (a[i]<=secondMin)
           {
               secondMin=a[i];
           }
       }
       System.out.println("Smallest Element:"+minElement);
       System.out.println("Second Smallest:"+secondMin);


   }
}

