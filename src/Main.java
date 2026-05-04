import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Text eingeben:");
        String input = scanner.nextLine();

        System.out.println("Key festlegen:");
        int key = scanner.nextInt();

        char[] pass_hash = new char[input.length()];

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);

            if (Character.isLetter(c)) {
                char basis = Character.isLowerCase(c) ? 'a' : 'A';
                pass_hash[i] = (char) (basis + (c - basis + key % 26 + 26) % 26);
            } else {
                pass_hash[i] = c;
            }
        }

        System.out.print("Verschlüsselter Text: ");
        System.out.println(pass_hash);
    }
}