import java.util.Scanner;

public class Exp74_2 {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		try {
			
			int input=sc.nextInt();
			System.out.println(input);
			
		} catch (Exception e) {
			System.out.println("入力データが不正です");
		}finally {
			sc.close();
		}
	}

}
