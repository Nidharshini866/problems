
    public class Rotatearr {
	public void rotate(int arr[],int d)
	{
		int a =1;
		while(a<=d)
		{
			int f = arr[0];
		for(int i=0;i<arr.length-1;i++)
			{
				arr[i]=arr[i+1];
			}
			 arr[arr.length-1] = f;
			a++;
		}
	}
	public static void main(String[] args) {
		int arr[] = {1,2,3,4,5,6};
		int d=2;
		Rotatearr r = new Rotatearr();
		 r.rotate(arr,d);
		for(int i=0;i<arr.length;i++)
		{
			System.out.print(arr[i]+" ");
		}
	}

}

