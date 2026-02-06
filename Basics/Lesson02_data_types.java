import java.util.Scanner;

class Lesson02_data_types {
    public static void printSize(String userInput) {
        switch (userInput) {
            case "byte":
                // byte
                System.out.printf("byte range: \n");
                System.out.println(Byte.MIN_VALUE);
                System.out.println(Byte.MAX_VALUE);
                break;
            case "short":
                // short
                System.out.printf("short range: \n");
                System.out.println(Short.MIN_VALUE);
                System.out.println(Short.MAX_VALUE);
                break;
            case "int":
                // int
                System.out.printf("int range: \n");
                System.out.println(Integer.MIN_VALUE);
                System.out.println(Integer.MAX_VALUE);
                break;
            case "long":
                // long
                System.out.printf("long range: \n");
                System.out.println(Long.MIN_VALUE);
                System.out.println(Long.MAX_VALUE);
                break;
            case "float":
                // float
                System.out.printf("float range: \n");
                System.out.println(Float.MIN_VALUE);
                System.out.println(Float.MAX_VALUE);
                break;
            case "double":
                // double
                System.out.printf("double range: \n");
                System.out.println(Double.MIN_VALUE);
                System.out.println(Double.MAX_VALUE);
                break;
            default:
                break;
        }
    }

    public static void printDataTypes() {
        int i = 100;
        byte b = 11;
        short s = 12;
        long l = 25l;
        char c = 'a';
        String str = "Hello";
        float f = 12.555f;
        double d = 13.66;
        boolean bool = true;
        System.out.printf("i = %d, b = %d, s = %d, l = %d, c = %c, str = %s, f = %f, d = %f bool= %b\n", i, b, s, l, c,
                str, f,
                d, bool);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a data type to get it's range");
        String userInput = scanner.nextLine();
        printSize(userInput);
        printDataTypes();
        scanner.close();
    }
}
