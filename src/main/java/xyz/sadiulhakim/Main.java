package xyz.sadiulhakim;

import java.util.Scanner;

public class Main {
    private static final Scanner input = new Scanner(System.in);
    private static final CharacterStorage storage = CharacterStorage.getInstance();

    public static void main(String[] args) {
        Runtime.getRuntime().addShutdownHook(new Thread(input::close));
        System.out.println("Welcome to Hakim Cipher. Ready to send private messages!");
        manage();
    }

    private static void manage() {
        while (true) {
            System.out.println("-1. Exit");
            System.out.println("1. Encipher");
            System.out.println("2. Decipher");
            int option = input.nextInt();
            input.nextLine();
            if (option == -1) {
                break;
            } else if (option == 1) {
                encipher();
            } else if (option == 2) {
                decipher();
            } else {
                System.out.println("Invalid option!");
            }
        }
    }

    private static void decipher() {
        System.out.println("Enter Cipher: ");
        String text = input.nextLine();
        if (text.equals("q")) {
            return;
        }

        System.out.println("Enter steps: ");
        int steps;
        try {
            steps = Integer.parseInt(input.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number, try again.");
            return;
        }
        serveDecipher(text, steps);
    }

    private static void serveDecipher(String text, int steps) {

        StringBuilder sb = new StringBuilder();
        for (char ch : text.toCharArray()) {
            if (ch == ' ') {
                sb.append(ch);
                continue;
            }

            if (ch < 'a' || ch > 'z') {
                sb.append(ch);
                continue;
            }

            CharacterNode characterNode = storage.get(ch);
            sb.append(storage.getPrev(characterNode, steps).getValue());
        }

        System.out.println(sb);
    }

    private static void encipher() {

        System.out.println("Enter Text: ");
        String text = input.nextLine().trim();
        if (text.equals("q")) {
            return;
        }

        System.out.println("Enter steps: ");
        int steps;
        try {
            steps = Integer.parseInt(input.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number, try again.");
            return;
        }
        serveEncipher(text, steps);
    }

    private static void serveEncipher(String text, int steps) {

        text = text.toLowerCase();
        StringBuilder sb = new StringBuilder();
        for (char ch : text.toCharArray()) {
            if (ch == ' ') {
                sb.append(ch);
                continue;
            }

            if (ch < 'a' || ch > 'z') {
                sb.append(ch);
                continue;
            }

            CharacterNode characterNode = storage.get(ch);
            sb.append(storage.getNext(characterNode, steps).getValue());
        }

        System.out.println(sb);
    }
}
