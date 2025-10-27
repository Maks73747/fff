public class BubbleSort {

    public static void bubbleSort(int[] array) {
        int n = array.length;

        // Проходим по всем элементам массива
        for (int i = 0; i < n - 1; i++) {
            // Сравниваем соседние элементы
            for (int j = 0; j < n - i - 1; j++) {
                // Если текущий элемент больше следующего, меняем их местами
                if (array[j] > array[j + 1]) {
                    // Обмен элементов
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {
        int[] numbers = {64, 34, 25, 12, 22, 11, 90};

        System.out.println("Исходный массив:");
        printArray(numbers);

        bubbleSort(numbers);

        System.out.println("Отсортированный массив:");
        printArray(numbers);
    }

    public static void printArray(int[] array) {
        for (int value : array) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}