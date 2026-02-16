import java.util.Scanner;

public class DatumISlova {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Unesi niz znakova:");
        String unos = sc.nextLine();

        int brojSlova = 0;
        int brojBrojeva = 0;

        for (int i = 0; i < unos.length(); i++) {
            char c = unos.charAt(i);

            if (Character.isLetter(c)) {
                brojSlova++;
            } else if (Character.isDigit(c)) {
                brojBrojeva++;
            }
        }

        System.out.println("Broj slova: " + brojSlova);
        System.out.println("Broj brojeva: " + brojBrojeva);
    }
}
