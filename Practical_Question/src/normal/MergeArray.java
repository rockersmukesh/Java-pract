package normal;

public class MergeArray {

	public static void main(String[] args) {
		int[] arr1 = {1,2,3,4,5,6,7,8};
		int[] arr2 = {9,10,11,12,13,14};
		int[] mergedArr = new int[arr1.length + arr2.length];
		System.arraycopy(arr1, 0, mergedArr, 0, arr1.length);
		System.arraycopy(arr2, 0, mergedArr, arr1.length, arr2.length);
		
		for(int element : mergedArr) {
			System.out.print(element + " ");
		}
	}

}
