import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Translator translator = new Translator();
        translator.preload();

        Scanner scanner = new Scanner(System.in);

        System.out.println("Перекладач англійсько-українських фраз");
        System.out.println("====================================");

        // Додаткові слова від користувача
        System.out.print("Хочете додати власні слова до словника? (так/ні): ");
        if (scanner.nextLine().trim().equalsIgnoreCase("так")) {
            while (true) {
                System.out.print("Введіть англійське слово (або 'stop' щоб закінчити): ");
                String eng = scanner.nextLine().trim().toLowerCase();
                if (eng.equals("stop"))
                    break;

                System.out.print("Введіть український переклад: ");
                String ukr = scanner.nextLine().trim().toLowerCase();
                translator.addWord(eng, ukr);
                System.out.println("✅ Додано: " + eng + " → " + ukr);
            }
        }

        // Переклад фрази
        System.out.println("\nВведіть англійську фразу для перекладу:");
        String phrase = scanner.nextLine();

        String translated = translator.translate(phrase);
        System.out.println("\nПереклад українською:");
        System.out.println(translated);
    }
}
