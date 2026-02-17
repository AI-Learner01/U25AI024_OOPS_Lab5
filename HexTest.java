import java.util.Scanner;

class Hexexception extends Exception {
    public Hexexception(String msg) {
        super(msg);
    }
}

public class HexTest {

    static void checkHex(String str) throws Hexexception {
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (!((ch >= '0' && ch <= '9') ||
                  (ch >= 'A' && ch <= 'F') ||
                  (ch >= 'a' && ch <= 'f'))) {
                throw new Hexexception("Not a Hexadecimal Number");
            }
        }
        System.out.println("Hexadecimal Number");
    }

    public static void main(String[] args) {

        System.out.println("Enter hex no. :");
        Scanner sc = new Scanner(System.in);
        String number = sc.nextLine();

        try {
            checkHex(number);
        } catch (Hexexception e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Main End");
        }
    }
}
