public class Lesson03_strings {
    public static void main(String[] args) {
        String str1 = "Amar Panchal";
        String str2 = "Amar Panchal";
        String str3 = new String("Amar Panchal");
        String str4 = new String(str1);
        System.out.println(str1 == str2);
        System.out.println(str1 == str3);
        System.out.println(str1 == str4);
        System.out.println(str4.equals(str3));
    }
}
