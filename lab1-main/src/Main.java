public class Main {
    public static void main(String[] args) {

        BmiCalculator person = new BmiCalculator(80.0, 1.52);


        System.out.println("Вага: " + person.getWeight() + " кг");
        System.out.println("Зріст: " + person.getHeight() + " м");
        System.out.println("ІМТ: " + String.format("%.2f", person.getBmi()));
        System.out.println("Категорія: " + person.getBmiCategory());

        System.out.println("\n--- Зміна даних ---");

        person.setWeight(65.0);
        System.out.println("Нова вага: " + person.getWeight() + " кг");
        System.out.println("Новий ІМТ: " + String.format("%.2f", person.getBmi()));
        System.out.println("Нова категорія: " + person.getBmiCategory());
    }
}