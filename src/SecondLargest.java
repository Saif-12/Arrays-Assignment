import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class SecondLargest {
	
	public static void main(String[] args) {
		
//		int arr[]= {10,10,10,10,10,10};
//		
//		int max=Integer.MIN_VALUE;
//	      for(int i=0;i<arr.length;i++)
//	      {
//	          max=Math.max(arr[i],max);
//	      }
//	      
//	      //System.out.print(max);
//	      
//	      for(int i=0;i<arr.length;i++)
//	      {
//	    	  if(arr[i]==max)
//	    	  {
//	    		  arr[i]=-1;
//	    	  }
//	      }
//	      for(int a:arr) System.out.print(a);
		
		int arr[] = {2, 1, 5, 5, 5, 5, 6, 6, 6, 6, 6};
		ArrayList<Integer> majority = findMajority(arr);
		System.out.println(majority);
		
	}
	
	public static ArrayList<Integer> findMajority(int[] arr) {
        // Code here
        
        ArrayList<Integer> al=new ArrayList<>();
        Map<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<arr.length;i++)
        {
            int num=arr[i];
            if(map.containsKey(num))
            {
                map.put(num,map.get(num)+1);
            }
            else
            {
                map.put(num,1);
            }
        }
        
        for(Map.Entry<Integer,Integer> e: map.entrySet())
        {
            if(e.getKey()>arr.length/3)
            {
            	al.add(e.getKey());
            }
        }
      //   List<Integer> collect = al.stream().sorted().collect(Collectors.toList());
        return al;
         //Welcome to Coding word
        // Welcome to Sajjanpur
    }

}
