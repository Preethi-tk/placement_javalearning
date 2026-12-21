package array;

public class moveszerostoanbefore {

	public static void main(String[] args) {
		int arr[]= {0,5,0,3,8,0,2};
		int j=arr.length-1;
		for(int i=0; i<j; i++) {
			if(arr[i]!=0) {
				int temp=arr[i];
				arr[i]=arr[j];
				arr[j]=temp;
				j--;
			}
		}
		System.out.print("Before moving zeros:"+" ");
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]);
		}
	}

}
