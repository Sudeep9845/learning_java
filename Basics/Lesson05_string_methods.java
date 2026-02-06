public class Lesson05_string_methods {
    public static void main(String[] args) {
        String str1 = new String("Amar Panchal");
        String str2 = new String("amar Panchal");
        // length()
        System.out.printf("Length of str1 = %d\n", str1.length());
        // indexOf()
        System.out.printf("P is at %d in str1\n", str1.indexOf("P"));
        // charAt()
        System.out.printf("%s is present at 5 in str1\n", str1.charAt(5));
        // substring()
        System.out.printf("%s is a substring of str1\n", str1.substring(5, str1.length()));
        // compareTo
        System.out.printf("%d\n", str1.compareTo(str2));
        // compareToIgnoreCase
        System.out.printf("%d\n", str1.compareToIgnoreCase(str2));
        // equals
        System.out.printf("%b\n", str1.equals(str2));
        // equalsIgnoreCase
        System.out.printf("%b\n", str1.equalsIgnoreCase(str2));
        // contains
        System.out.printf("%b\n", str1.contains("Panchal"));
        // toUpperCase
        System.out.printf("%s\n", str1.toUpperCase());
        // toLowerCase
        System.out.printf("%s\n", str1.toLowerCase());

    }
}
