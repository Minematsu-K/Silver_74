
public class Exp74_1 {

	public static void main(String[] args) {
		
		try {
			int value=Integer.parseInt(args[0]);
			System.out.println("入力："+value);
		} catch (NumberFormatException e) {
			System.out.println("入力データが不正です");
		}catch(ArrayIndexOutOfBoundsException e) { 
			System.out.println("入力データが不正です");
		}
		
		try {
			int value2=Integer.parseInt(args[0]);
			System.out.println("入力："+value2);
		} catch (NumberFormatException |ArrayIndexOutOfBoundsException e) {
			
		}
		
		throw new IllegalArgumentException("残高不足です"); 
	}

}
