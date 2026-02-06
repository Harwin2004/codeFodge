package training;

public class GameOfTwoStack {
	public static void main(String[] args) {
		int arr1[] = {4, 2, 4, 6, 1};
		int arr2[] = {2, 1, 8, 5};
		target = 10;
		parse(0, 0, arr1, arr2, 0, 0);
		System.out.println(maxMoves);
	}
	static int target;
	static int maxMoves;
	static void parse(int i, int j, int[] arr1, int[] arr2, int sum, int moves) {
		if(sum > target) {
			maxMoves = Math.max(maxMoves, moves - 1);
			return;
		}else if(i == arr1.length && j == arr2.length) {
			maxMoves = Math.max(maxMoves, moves);
			return;
		}
		if(i < arr1.length) parse(i+1, j, arr1, arr2, sum + arr1[i], moves + 1);
		
		if(j < arr2.length) parse(i, j + 1, arr1, arr2, sum + arr2[j], moves + 1);
	}
}
