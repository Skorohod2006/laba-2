import java.util.Scanner;

public class FenwickTreeApp1 {
    private static Scanner scanner;
    private static FenwickTree fenwickTree;
    private static int[] originalArray;
    private static int arraySize;

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            } else {
                System.out.println("ошибка: введите целое число");
                scanner.next();
            }
        }
    }

    private static void visualize(boolean showOriginalArray) {
        System.out.println("\n=== визуализация ===");
        
        if (showOriginalArray) {
            System.out.println("исходный массив:");
            System.out.print("| индекс: |");
            for (int i = 0; i < arraySize; i++) {
                System.out.printf(" %5d |", i);
            }
            System.out.println();
            System.out.print("| значение:|");
            for (int i = 0; i < arraySize; i++) {
                System.out.printf(" %5d |", originalArray[i]);
            }
            System.out.println();
        }

        System.out.println("дерево фенвика:");
        if (fenwickTree != null) {
            fenwickTree.printTree();
        } else {
            System.out.println("дерево не инициализировано");
        }
    }

    private static void initializeTree() {
        arraySize = readInt("введите размер массива: ");
        if (arraySize <= 0) {
            System.out.println("размер должен быть больше 0");
            return;
        }

        fenwickTree = new FenwickTree(arraySize);
        originalArray = new int[arraySize];

        System.out.println("введите " + arraySize + " чисел через пробел:");
        
        String line = scanner.nextLine();
        String[] parts = line.trim().split("\\s+");
        
        if (parts.length < arraySize) {
             System.out.println("ошибка: введено только " + parts.length + " чисел");
             return;
        }

        for (int i = 0; i < arraySize; i++) {
            try {
                originalArray[i] = Integer.parseInt(parts[i]);
            } catch (NumberFormatException e) {
                System.out.println("ошибка: неверный формат числа");
                return;
            }
        }

        fenwickTree.build(originalArray);
        System.out.println("дерево построено");
        visualize(true);
    }

    private static void handleUpdate() {
        if (fenwickTree == null) {
            System.out.println("ошибка: дерево не инициализировано");
            return;
        }

        System.out.println("\n* обновление элемента *");

        int index = readInt("введите индекс [0-" + (arraySize - 1) + "]: ");
        if (index < 0 || index >= arraySize) {
            System.out.println("ошибка: индекс вне диапазона");
            return;
        }

        int newValue = readInt("введите новое значение: ");

        int delta = newValue - originalArray[index];  // вычисление разницы
        
        int oldValue = originalArray[index];
        originalArray[index] = newValue;
        fenwickTree.update(index, delta);

        System.out.printf("элемент %d изменен с %d на %d\n", index, oldValue, newValue);
        visualize(true);
    }

    private static void handlePrefixSum() {
        if (fenwickTree == null) {
            System.out.println("ошибка: дерево не инициализировано");
            return;
        }

        System.out.println("\n* префиксная сумма *");
        int index = readInt("введите конечный индекс [0-" + (arraySize - 1) + "]: ");

        if (index < 0 || index >= arraySize) {
            System.out.println("ошибка: индекс вне диапазона");
            return;
        }

        int sum = fenwickTree.prefixSum(index);
        System.out.printf("префиксная сумма = %d\n", sum);
    }

    private static void handleRangeSum() {
        if (fenwickTree == null) {
            System.out.println("ошибка: дерево не инициализировано");
            return;
        }

        System.out.println("\n* сумма на отрезке *");
        int left = readInt("введите левый индекс [0-" + (arraySize - 1) + "]: ");
        int right = readInt("введите правый индекс [0-" + (arraySize - 1) + "]: ");

        if (left < 0 || right >= arraySize || left > right) {
            System.out.println("ошибка: некорректный диапазон");
            return;
        }

        int sum = fenwickTree.rangeSum(left, right);
        System.out.printf("сумма на отрезке = %d\n", sum);
    }

    public static void main(String[] args) {
        scanner = new Scanner(System.in);
        System.out.println("дерево фенвика");

        int choice;
        boolean running = true;

        while (running) {
            System.out.println("\n" + "=".repeat(40));
            System.out.println("выберите операцию:");
            System.out.println("1. построить дерево");
            System.out.println("2. обновить элемент");
            System.out.println("3. префиксная сумма");
            System.out.println("4. сумма на отрезке");
            System.out.println("5. визуализация");
            System.out.println("0. выход");
            System.out.println("=".repeat(40));

            choice = readInt("ваш выбор: ");

            try {
                switch (choice) {
                    case 1:
                        initializeTree();
                        break;
                    case 2:
                        handleUpdate();
                        break;
                    case 3:
                        handlePrefixSum();
                        break;
                    case 4:
                        handleRangeSum();
                        break;
                    case 5:
                        visualize(true);
                        break;
                    case 0:
                        running = false;
                        System.out.println("завершение работы");
                        break;
                    default:
                        System.out.println("некорректный выбор");
                }
            } catch (Exception e) {
                System.out.println("ошибка: " + e.getMessage());
            }
        }
        scanner.close();
    }
}
