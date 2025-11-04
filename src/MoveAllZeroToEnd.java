
public class MoveAllZeroToEnd {
	
	public static void main(String[] args) {
		
		int arr[] = {3, 5, 0, 0, 4};
		
		
		
		int n=arr.length;
	       int k=0;
	       for(int i=0;i<n;i++)
	       {
	           if(arr[i]>0)
	           {
	              arr[k++]=arr[i]; 
	           }
	       }
	       
	       for(int i=k;i<n;i++)
	       {
	           arr[i]=0;
	       }
		for(int a:arr) System.out.println(a);
	}

}
