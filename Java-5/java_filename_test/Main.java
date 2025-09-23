public class Main {
    public static void main(String[] args) {
        FilenameGenerator generator = new FilenameGenerator();

        // Генерация имени файла длиной 12 символов
        String filename = generator.generate(12);
        System.out.println("Сгенерированное имя файла: " + filename);

        // Пример вызова исключения при длине меньше 8
        try {
            generator.generate(5);
        } catch (IllegalArgumentException e) {
            System.out.println("Исключение: " + e.getMessage());
        }
    }
}
