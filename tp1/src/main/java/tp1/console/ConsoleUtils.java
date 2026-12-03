package tp1.console;

import java.util.Scanner;

// Boîte à outils partagée par tous les menus.
public final class ConsoleUtils {

    public static final Scanner SCANNER = new Scanner(System.in);

    private ConsoleUtils() { }

    public static String lireString(String message) {
        while (true) {
            System.out.print(message);
            String s = SCANNER.nextLine().trim();
            if (!s.isEmpty()) return s;
            System.out.println(" La saisie ne peut pas être vide.");
        }
    }

    public static int lireInt(String message) {
        while (true) {
            System.out.print(message);
            try { return Integer.parseInt(SCANNER.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println(" Nombre entier attendu."); }
        }
    }

    public static long lireLong(String message) {
        while (true) {
            System.out.print(message);
            try { return Long.parseLong(SCANNER.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println(" Nombre entier attendu."); }
        }
    }

    public static double lireDouble(String message) {
        while (true) {
            System.out.print(message);
            try { return Double.parseDouble(SCANNER.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println(" Nombre décimal attendu."); }
        }
    }

    public static String lireStringAvecDefaut(String message, String defaut) {
        System.out.print(message + " [" + defaut + "] : ");
        String s = SCANNER.nextLine().trim();
        return s.isEmpty() ? defaut : s;
    }

    public static double lireDoubleAvecDefaut(String message, double defaut) {
        while (true) {
            System.out.print(message + " [" + defaut + "] : ");
            String s = SCANNER.nextLine().trim();
            if (s.isEmpty()) return defaut;
            try { return Double.parseDouble(s); }
            catch (NumberFormatException e) { System.out.println(" Nombre décimal attendu."); }
        }
    }

    public static long lireLongAvecDefaut(String message, long defaut) {
        while (true) {
            System.out.print(message + " [" + defaut + "] : ");
            String s = SCANNER.nextLine().trim();
            if (s.isEmpty()) return defaut;
            try { return Long.parseLong(s); }
            catch (NumberFormatException e) { System.out.println(" Nombre entier attendu."); }
        }
    }

    public static void pause() {
        System.out.print("\nAppuyez sur Entrée pour continuer...");
        SCANNER.nextLine();
    }

    public static void titre(String s) {
        System.out.println("\n========== " + s + " ==========");
    }
}
