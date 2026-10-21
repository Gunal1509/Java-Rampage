import java.util.*;
import java.lang.Math;
public class missingelement{
    public static void main(String[]args)
    {
        int[] nums=new int[]{4,3,2,7,8,2,3,1};
        int index;
        for(int i=0;i<nums.length;i++)
        {
            index=Math.abs(nums[i])-1;
            if(nums[index]>0)
            {
                nums[index]=-nums[index];
            }
        }
        List<Integer> res= new ArrayList<>();
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]>0)
            {
                res.add(i+1);
            }
        }
        System.out.println(res);
    }
}