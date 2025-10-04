import java.util.Random;
import java.util.Scanner;
import java.util.Arrays;

public class Lab1 {
    
    // ========== ЗАДАНИЕ 1 ==========
    
    // Задача 6
    public static boolean isUpperCase(char x) {
        return x >= 'A' && x <= 'Z';
    }
    
    // Задача 7
    public static boolean isInRange(int a, int b, int num) {
        int min = Math.min(a, b);
        int max = Math.max(a, b);
        return num >= min && num <= max;
    }
    
    // Задача 8
    public static boolean isDivisor(int a, int b) {
        return (a != 0 && b % a == 0) || (b != 0 && a % b == 0);
    }
    
    // Задача 9
    public static boolean isEqual(int a, int b, int c) {
        return a == b && b == c;
    }
    
    // Задача 10
    public static int lastNumSum(int a, int b) {
        return (a % 10) + (b % 10);
    }
    
    // ========== ЗАДАНИЕ 2 ==========
    
    // Задача 6
    public static boolean sum3(int x, int y, int z) {
        return x + y == z || x + z == y || y + z == x;
    }
    
    // Задача 7
    public static int sum2(int x, int y) {
        int sum = x + y;
        return (sum >= 10 && sum <= 19) ? 20 : sum;
    }
    
    // Задача 8
    public static String age(int x) {
        if (x % 10 == 1 && x % 100 != 11) {
            return x + " год";
        } else if ((x % 10 == 2 || x % 10 == 3 || x % 10 == 4) && 
                  (x % 100 != 12 && x % 100 != 13 && x % 100 != 14)) {
            return x + " года";
        } else {
            return x + " лет";
        }
    }
    
    // Задача 9
    public static String day(int x) {
        switch (x) {
            case 1: return "понедельник";
            case 2: return "вторник";
            case 3: return "среда";
            case 4: return "четверг";
            case 5: return "пятница";
            case 6: return "суббота";
            case 7: return "воскресенье";
            default: return "это не день недели";
        }
    }
    
    // // Задача 10
    //     public static void printDays(String x) {
    //         switch (x) {
    //             case "понедельник":
    //                 System.out.print("понедельник ");
    //             case "вторник":
    //                 System.out.print("вторник ");
    //             case "среда":
    //                 System.out.print("среда ");
    //             case "четверг":
    //                 System.out.print("четверг ");
    //             case "пятница":
    //                 System.out.print("пятница ");
    //             case "суббота":
    //                 System.out.print("суббота ");
    //             case "воскресенье":
    //                 System.out.print("воскресенье");
    //                 break;
    //             default:
    //                 System.out.print("это не день недели");
    //         }
    //         System.out.println();
    //     }
    
    // ========== ЗАДАНИЕ 3 ==========
    
    // Задача 6
    public static boolean equalNum(int x) {
        if (x < 10) return true;
        
        int lastDigit = x % 10;
        x /= 10;
        
        while (x > 0) {
            if (x % 10 != lastDigit) {
                return false;
            }
            x /= 10;
        }
        return true;
    }
    
    // Задача 7
    public static void square(int x) {
        for (int i = 0; i < x; i++) {
            for (int j = 0; j < x; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
    // Задача 8
    public static void leftTriangle(int x) {
        for (int i = 1; i <= x; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
    // Задача 9
    public static void rightTriangle(int x) {
        for (int i = 1; i <= x; i++) {
            // Пробелы
            for (int j = 0; j < x - i; j++) {
                System.out.print(" ");
            }
            // Звезды
            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
    // Задача 10
    public static void guessGame() {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        
        int secret = random.nextInt(10);
        int attempts = 0;
        int guess;
        
        do {
            System.out.print("Введите число от 0 до 9: ");
            guess = getValidIntInput(scanner, 0, 9);
            attempts++;
            
            if (guess == secret) {
                System.out.println("Вы угадали!");
            } else {
                System.out.println("Вы не угадали!");
            }
        } while (guess != secret);
        
        System.out.println("Вы отгадали число за " + attempts + " попытки");
    }
    
    // ========== ЗАДАНИЕ 4 ==========
    
    // Задача 6
    public static void reverse(int[] arr) {
        for (int i = 0; i < arr.length / 2; i++) {
            int temp = arr[i];
            arr[i] = arr[arr.length - 1 - i];
            arr[arr.length - 1 - i] = temp;
        }
    }
    
    // Задача 7
    public static int[] reverseBack(int[] arr) {
        int[] result = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            result[i] = arr[arr.length - 1 - i];
        }
        return result;
    }
    
    // Задача 8
    public static int[] concat(int[] arr1, int[] arr2) {
        int[] result = new int[arr1.length + arr2.length];
        System.arraycopy(arr1, 0, result, 0, arr1.length);
        System.arraycopy(arr2, 0, result, arr1.length, arr2.length);
        return result;
    }
    
    // Задача 9
    public static int[] findAll(int[] arr, int x) {
        int count = 0;
        for (int num : arr) {
            if (num == x) count++;
        }
        
        int[] result = new int[count];
        int index = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) {
                result[index++] = i;
            }
        }
        return result;
    }
    
    // Задача 10
    public static int[] deleteNegative(int[] arr) {
        int count = 0;
        for (int num : arr) {
            if (num >= 0) count++;
        }
        
        int[] result = new int[count];
        int index = 0;
        for (int num : arr) {
            if (num >= 0) {
                result[index++] = num;
            }
        }
        return result;
    }
    
    // ========== ВСПОМОГАТЕЛЬНЫЕ МЕТОДЫ ==========
    
    private static int getValidIntInput(Scanner scanner, int min, int max) {
        while (true) {
            try {
                int input = scanner.nextInt();
                if (input >= min && input <= max) {
                    return input;
                } else {
                    System.out.print("Число должно быть от " + min + " до " + max + ". Попробуйте снова: ");
                }
            } catch (Exception e) {
                System.out.print("Ошибка ввода. Введите целое число: ");
                scanner.next(); // очистка буфера
            }
        }
    }
    
    // private static String getValidDayInput(Scanner scanner) {
    //     String[] days = {"понедельник", "вторник", "среда", "четверг", "пятница", "суббота", "воскресенье"};
        
    //     // Очистка буфера после предыдущего ввода
    //     if (scanner.hasNextLine()) {
    //         scanner.nextLine();
    //     }
        
    //     while (true) {
    //         System.out.print("Введите день недели: ");
    //         String input = scanner.nextLine().trim().toLowerCase();
            
    //         for (String day : days) {
    //             if (day.equals(input)) {
    //                 return input;
    //             }
    //         }
    //         System.out.println("Неверный день недели. Допустимые значения: понедельник, вторник, среда, четверг, пятница, суббота, воскресенье");
    //     }
    // }
    
    // ========== ГЛАВНЫЙ МЕТОД ==========
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== ЛАБОРАТОРНАЯ РАБОТА №1 ===");
        System.out.println("Анянов Кирилл ИТ-4");
        System.out.println("Вариант 2");
        System.out.println();
        
        // Задание 1
        System.out.println("=== ЗАДАНИЕ 1 ===");
        
        // Задача 6
        System.out.println("Задача 6 - Большая буква:");
        System.out.println("isUpperCase('D'): " + isUpperCase('D'));
        System.out.println("isUpperCase('q'): " + isUpperCase('q'));
        System.out.println();
        
        // Задача 7
        System.out.println("Задача 7 - Диапазон:");
        System.out.println("isInRange(5, 1, 3): " + isInRange(5, 1, 3));
        System.out.println("isInRange(2, 15, 33): " + isInRange(2, 15, 33));
        System.out.println();
        
        // Задача 8
        System.out.println("Задача 8 - Делитель:");
        System.out.println("isDivisor(3, 6): " + isDivisor(3, 6));
        System.out.println("isDivisor(2, 15): " + isDivisor(2, 15));
        System.out.println();
        
        // Задача 9
        System.out.println("Задача 9 - Равенство:");
        System.out.println("isEqual(3, 3, 3): " + isEqual(3, 3, 3));
        System.out.println("isEqual(2, 15, 2): " + isEqual(2, 15, 2));
        System.out.println();
        
        // Задача 10
        System.out.println("Задача 10 - Многократный вызов:");
        int result = lastNumSum(5, 11);
        result = lastNumSum(result, 123);
        result = lastNumSum(result, 14);
        result = lastNumSum(result, 1);
        System.out.println("Многократный вызов: " + result);
        System.out.println();
        
        // Задание 2
        System.out.println("=== ЗАДАНИЕ 2 ===");
        
        // Задача 6
        System.out.println("Задача 6 - Тройная сумма:");
        System.out.println("sum3(5, 7, 2): " + sum3(5, 7, 2));
        System.out.println("sum3(8, -1, 4): " + sum3(8, -1, 4));
        System.out.println();
        
        // Задача 7
        System.out.println("Задача 7 - Двойная сумма:");
        System.out.println("sum2(5, 7): " + sum2(5, 7));
        System.out.println("sum2(8, -1): " + sum2(8, -1));
        System.out.println();
        
        // Задача 8
        System.out.println("Задача 8 - Возраст:");
        System.out.println("age(5): " + age(5));
        System.out.println("age(31): " + age(31));
        System.out.println("age(44): " + age(44));
        System.out.println("age(12): " + age(12));
        System.out.println();
        
        // Задача 9
        System.out.println("Задача 9 - День недели:");
        System.out.println("day(5): " + day(5));
        System.out.println("day(1): " + day(1));
        System.out.println("day(8): " + day(8));
        System.out.println();
        
        // // Задача 10
        // System.out.println("Задача 10 - Вывод дней недели:");
        // String dayInput = getValidDayInput(scanner);
        // System.out.print("Результат: ");
        // printDays(dayInput);
        // System.out.println();
        
        // Задание 3
        System.out.println("=== ЗАДАНИЕ 3 ===");
        
        // Задача 6
        System.out.println("Задача 6 - Одинаковость:");
        System.out.println("equalNum(1111): " + equalNum(1111));
        System.out.println("equalNum(1211): " + equalNum(1211));
        System.out.println("equalNum(7): " + equalNum(7));
        System.out.println();
        
        // Задача 7
        System.out.println("Задача 7 - Квадрат:");
        System.out.println("Квадрат 3x3:");
        square(3);
        System.out.println("Квадрат 4x4:");
        square(4);
        System.out.println();
        
        // Задача 8
        System.out.println("Задача 8 - Левый треугольник:");
        System.out.println("Треугольник высотой 4:");
        leftTriangle(4);
        System.out.println();
        
        // Задача 9
        System.out.println("Задача 9 - Правый треугольник:");
        System.out.println("Треугольник высотой 4:");
        rightTriangle(4);
        System.out.println();
        
        // Задача 10
        System.out.println("Задача 10 - Угадайка:");
        guessGame();
        System.out.println();
        
        // Задание 4
        System.out.println("=== ЗАДАНИЕ 4 ===");
        
        // Задача 6
        System.out.println("Задача 6 - Реверс:");
        int[] arr1 = {1, 2, 3, 4, 5};
        System.out.println("Исходный массив: " + Arrays.toString(arr1));
        reverse(arr1);
        System.out.println("После reverse: " + Arrays.toString(arr1));
        System.out.println();
        
        // Задача 7
        System.out.println("Задача 7 - Возвратный реверс:");
        int[] arr2 = {1, 2, 3, 4, 5};
        int[] reversed = reverseBack(arr2);
        System.out.println("Исходный массив: " + Arrays.toString(arr2));
        System.out.println("После reverseBack: " + Arrays.toString(reversed));
        System.out.println();
        
        // Задача 8
        System.out.println("Задача 8 - Объединение:");
        int[] arr3 = {1, 2, 3};
        int[] arr4 = {7, 8, 9};
        int[] concatenated = concat(arr3, arr4);
        System.out.println("arr1: " + Arrays.toString(arr3));
        System.out.println("arr2: " + Arrays.toString(arr4));
        System.out.println("concat: " + Arrays.toString(concatenated));
        System.out.println();
        
        // Задача 9
        System.out.println("Задача 9 - Все вхождения:");
        int[] arr5 = {1, 2, 3, 8, 2, 2, 9};
        int[] found = findAll(arr5, 2);
        System.out.println("Массив: " + Arrays.toString(arr5));
        System.out.println("Индексы числа 2: " + Arrays.toString(found));
        System.out.println();
        
        // Задача 10
        System.out.println("Задача 10 - Удалить негатив:");
        int[] arr6 = {1, 2, -3, 4, -2, 2, -5};
        int[] positive = deleteNegative(arr6);
        System.out.println("Исходный массив: " + Arrays.toString(arr6));
        System.out.println("Без отрицательных: " + Arrays.toString(positive));
        System.out.println();
        
        System.out.println("=== ВЫПОЛНЕНИЕ ЗАВЕРШЕНО ===");
        scanner.close();
    }
}