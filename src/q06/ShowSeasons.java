package q06;

public class ShowSeasons {

	public static void main(String[] args) {

		int month = 4;

		switch (month) {

		case 1:
		case 2:
		case 12:
			System.out.println("冬");
			break;

		case 3:
		case 4:
		case 5:
			System.out.println("春");
			break;

		case 6:
		case 7:
		case 8:
			System.out.println("夏");

		case 9:
		case 10:
		case 11:
			System.out.println("秋");
			break;

		default:
			System.out.println(month + "月は存在しないです。");
			return;
		}
		// TODO 自動生成されたメソッド・スタブ

	}

}
