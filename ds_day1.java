/*
 * import java.util.Scanner;
 * 
 * public class ds_day1 {
 * public static void main(String[] args) {
 * Scanner sc = new Scanner(System.in);
 * System.out.print("Enter the first number: ");
 * int n = sc.nextInt();
 * System.out.print("Enter the second number: ");
 * int m = sc.nextInt();
 * int o = Math.abs((n % 100)) / 10;
 * int p = Math.abs((m % 100)) / 10;
 * int q = o + p;
 * System.out.println("the first number is " + m +
 * " and its last but one digit is " + o);
 * System.out.println("the second number is " + n +
 * " and its last but one digit is " + p);
 * System.out.println("the sum of last but one digits is " + q);
 * sc.close();
 * }
 * }
 * 
 * 
 * import java.util.Scanner;
 * 
 * public class ds_day1 {
 * public static void main(String[] args) {
 * Scanner sc = new Scanner(System.in);
 * System.out.print("Enter the first String: ");
 * String a = sc.nextLine();
 * System.out.print("Enter the Second String: ");
 * String b = sc.nextLine();
 * String c = a + b;
 * String d = a.concat(b);
 * System.out.println("The Combined string using + operator is: " + c);
 * System.out.println("The Combined string using concat() method is: " + d);
 * }
 * }
 */

/*
 * import java.util.Scanner;
 * 
 * public class ds_day1 {
 * public static String shortLongShort(String a, String b) {
 * if (a.length() < b.length()) {
 * return a + b + a;
 * } else {
 * return b + a + b;
 * }
 * }
 * 
 * public static void main(String[] args) {
 * Scanner sc = new Scanner(System.in);
 * System.out.print("Enter the first String: ");
 * String a = sc.nextLine();
 * System.out.print("Enter the Second String: ");
 * String b = sc.nextLine();
 * String c = shortLongShort(a, b);
 * System.out.println("output: " + c);
 * sc.close();
 * }
 * }
 * 
 * 
 * import java.util.Scanner;
 * 
 * public class ds_day1 {
 * public static String alternateStringCombiner(String a, String b) {
 * StringBuilder result = new StringBuilder();
 * int i = 0;
 * while (i < a.length() || i < b.length()) {
 * if (i < a.length()) {
 * result.append(a.charAt(i));
 * }
 * if (i < b.length()) {
 * result.append(b.charAt(i));
 * }
 * i++;
 * }
 * return result.toString();
 * }
 * 
 * public static void main(String[] args) {
 * Scanner sc = new Scanner(System.in);
 * System.out.print("Enter the first String: ");
 * String a = sc.nextLine();
 * System.out.print("Enter the Second String: ");
 * String b = sc.nextLine();
 * String result = alternateStringCombiner(a, b);
 * System.out.println("The Alternate Combined String is: " + result);
 * sc.close();
 * }
 * }
 */
