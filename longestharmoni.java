import java.util.HashMap;
import java.lang.Math;
public class longestharmoni{
    public static void main(String[] args)
    {
        int[] nums= new int[]{1,3,2,2,5,2,3,7};
        HashMap<Integer,Integer> fre=new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
             fre.put(nums[i], fre.getOrDefault(nums[i], 0) + 1);
        }
        int max_len=0;
        for(int num:fre.keySet())
        {
            if(fre.containsKey(num+1))
            {
            int length=fre.get(num)+fre.get(num+1);
            max_len=Math.max(max_len,length);
            }
        }
        System.out.println(max_len);
    }
}