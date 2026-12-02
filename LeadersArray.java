import java.util.*;
class LeadersArray
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number of elements");
        int n= sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        List<Integer> ans=new ArrayList<>(); 
        int maxi=Integer.MIN_VALUE;
        for(int j=n-1;j>=0;j--)
        {
            if(arr[j]>maxi)
            {
                maxi=arr[j];
                ans.add(arr[j]);
            }
        }
        System.out.println(ans);
        sc.close();



    }
}