import ru.bauman.task3.StringLengthArray;

public class Main {
    public static void main(String[] args) {
        StringLengthArray array = new StringLengthArray();

        array.add("Кот");
        array.add("Программирование");
        array.add("Дом");
        array.add("Привет");

        System.out.println("Все строки:");

        for (String s : array.toArray()) {
            System.out.println(s);
        }

        System.out.println("Количество: " + array.size());

        System.out.println("Самая длинная строка: "
                + array.getMaximum());

        System.out.println("Средняя длина: "
                + array.getAverageLength());
    }
}