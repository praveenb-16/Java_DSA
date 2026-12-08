package day_2;

public class String_Builders {
	public static void main(String [] args) {
		StringBuilder sb = new StringBuilder("Hello");
		
		sb.append(" Java");
		System.out.println(sb);
		sb.insert(5, " World");
		System.out.println(sb);
		sb.delete(5, 11);
		System.out.println(sb);
		sb.reverse();
		System.out.println(sb);
		sb.replace(0, 4, "Hi");
		System.out.println(sb);
		System.out.println(sb.charAt(1));
		System.out.println(sb.length());
		
		System.out.println(sb.toString());
		
	}

}
