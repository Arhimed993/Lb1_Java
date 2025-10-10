import java.util.Random;
import java.util.Scanner;
import java.util.Arrays;

public class Lab1 {
    
    // ========== ЗАДАНИЕ 1 ==========
    
    // Задача 6
    public boolean isUpperCase(char x) {
        return x >= 'A' && x <= 'Z';
    }
    
    // Задача 7
    public boolean isInRange(int a, int b, int num) {
        int min = Math.min(a, b);
        int max = Math.max(a, b);
        return num >= min && num <= max;
    }
    
    // Задача 8
    public boolean isDivisor(int a, int b) {
        return (a != 0 && b % a == 0) || (b != 0 && a % b == 0);
    }
    
    // Задача 9
    public boolean isEqual(int a, int b, int c) {
        return a == b && b == c;
    }
    
    // Задача 10
    public int lastNumSum(int a, int b) {
        return (a % 10) + (b % 10);
    }
    
    // ========== ЗАДАНИЕ 2 ==========
    
    // Задача 6
    public boolean sum3(int x, int y, int z) {
        return x + y == z || x + z == y || y + z == x;
    }
    
    // Задача 7
    public int sum2(int x, int y) {
        int sum = x + y;
        return (sum >= 10 && sum <= 19) ? 20 : sum;
    }
    
    // Задача 8
    public String age(int x) {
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
    public String day(int x) {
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
    
    // ========== ЗАДАНИЕ 3 ==========
    
    // Задача 6
    public boolean equalNum(int x) {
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
    public void square(int x) {
        for (int i = 0; i < x; i++) {
            for (int j = 0; j < x; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
    // Задача 8
    public void leftTriangle(int x) {
        for (int i = 1; i <= x; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
    // Задача 9
    public void rightTriangle(int x) {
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
    public void guessGame() {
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
    public void reverse(int[] arr) {
        for (int i = 0; i < arr.length / 2; i++) {
            int temp = arr[i];
            arr[i] = arr[arr.length - 1 - i];
            arr[arr.length - 1 - i] = temp;
        }
    }
    
    // Задача 7
    public int[] reverseBack(int[] arr) {
        int[] result = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            result[i] = arr[arr.length - 1 - i];
        }
        return result;
    }
    
    // Задача 8
    public int[] concat(int[] arr1, int[] arr2) {
        int[] result = new int[arr1.length + arr2.length];
        System.arraycopy(arr1, 0, result, 0, arr1.length);
        System.arraycopy(arr2, 0, result, arr1.length, arr2.length);
        return result;
    }
    
    // Задача 9
    public int[] findAll(int[] arr, int x) {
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
    public int[] deleteNegative(int[] arr) {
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
    
    private int getValidIntInput(Scanner scanner, int min, int max) {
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
    
    private int[] getIntArrayInput(Scanner scanner, String prompt) {
        System.out.print(prompt);
        int size = scanner.nextInt();
        int[] arr = new int[size];
        
        System.out.println("Введите " + size + " элементов массива:");
        for (int i = 0; i < size; i++) {
            System.out.print("Элемент " + (i + 1) + ": ");
            arr[i] = scanner.nextInt();
        }
        return arr;
    }
    
    private void printMenu() {
        System.out.println("\n=== МЕНЮ ВЫБОРА ЗАДАЧ ===");
        System.out.println("Формат: XY, где X - номер задания, Y - номер задачи");
        System.out.println("Например: 16 - Задание 1 Задача 6, 27 - Задание 2 Задача 7");
        System.out.println();
        System.out.println("Доступные задачи:");
        System.out.println("Задание 1: 16, 17, 18, 19, 110");
        System.out.println("Задание 2: 26, 27, 28, 29");
        System.out.println("Задание 3: 36, 37, 38, 39, 310");
        System.out.println("Задание 4: 46, 47, 48, 49, 410");
        System.out.println("0 - Выход");
        System.out.print("Выберите задачу: ");
    }
    
    // ========== ГЛАВНЫЙ МЕТОД ==========
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Lab1 lab1 = new Lab1();
        
        System.out.println("=== ЛАБОРАТОРНАЯ РАБОТА №1 ===");
        System.out.println("Анянов Кирилл ИТ-4");
        System.out.println("Вариант 2");
        
        while (true) {
            lab1.printMenu();
            int choice;
            try {
                choice = scanner.nextInt();
            } catch (Exception e) {
                System.out.println("Ошибка ввода! Введите число.");
                scanner.next();
                continue;
            }
            
            if (choice == 0) {
                System.out.println("Выход из программы.");
                break;
            }
            
            System.out.println("\n" + "=" .repeat(50));
            
            switch (choice) {
                // Задание 1
                case 16:
                    System.out.println("Задача 6 - Большая буква:");
                    System.out.print("Введите символ: ");
                    char ch = scanner.next().charAt(0);
                    System.out.println("isUpperCase('" + ch + "'): " + lab1.isUpperCase(ch));
                    break;
                    
                case 17:
                    System.out.println("Задача 7 - Диапазон:");
                    System.out.print("Введите первое число диапазона: ");
                    int a1 = scanner.nextInt();
                    System.out.print("Введите второе число диапазона: ");
                    int b1 = scanner.nextInt();
                    System.out.print("Введите число для проверки: ");
                    int num1 = scanner.nextInt();
                    System.out.println("isInRange(" + a1 + ", " + b1 + ", " + num1 + "): " + lab1.isInRange(a1, b1, num1));
                    break;
                    
                case 18:
                    System.out.println("Задача 8 - Делитель:");
                    System.out.print("Введите первое число: ");
                    int a2 = scanner.nextInt();
                    System.out.print("Введите второе число: ");
                    int b2 = scanner.nextInt();
                    System.out.println("isDivisor(" + a2 + ", " + b2 + "): " + lab1.isDivisor(a2, b2));
                    break;
                    
                case 19:
                    System.out.println("Задача 9 - Равенство:");
                    System.out.print("Введите первое число: ");
                    int a3 = scanner.nextInt();
                    System.out.print("Введите второе число: ");
                    int b3 = scanner.nextInt();
                    System.out.print("Введите третье число: ");
                    int c3 = scanner.nextInt();
                    System.out.println("isEqual(" + a3 + ", " + b3 + ", " + c3 + "): " + lab1.isEqual(a3, b3, c3));
                    break;
                    
                case 110:
                    System.out.println("Задача 10 - Многократный вызов:");
                    System.out.print("Введите первое число: ");
                    int a4 = scanner.nextInt();
                    System.out.print("Введите второе число: ");
                    int b4 = scanner.nextInt();
                    int result = lab1.lastNumSum(a4, b4);
                    System.out.print("Введите третье число: ");
                    int c4 = scanner.nextInt();
                    result = lab1.lastNumSum(result, c4);
                    System.out.print("Введите четвертое число: ");
                    int d4 = scanner.nextInt();
                    result = lab1.lastNumSum(result, d4);
                    System.out.print("Введите пятое число: ");
                    int e4 = scanner.nextInt();
                    result = lab1.lastNumSum(result, e4);
                    System.out.println("Многократный вызов: " + result);
                    break;
                
                // Задание 2
                case 26:
                    System.out.println("Задача 6 - Тройная сумма:");
                    System.out.print("Введите первое число: ");
                    int x1 = scanner.nextInt();
                    System.out.print("Введите второе число: ");
                    int y1 = scanner.nextInt();
                    System.out.print("Введите третье число: ");
                    int z1 = scanner.nextInt();
                    System.out.println("sum3(" + x1 + ", " + y1 + ", " + z1 + "): " + lab1.sum3(x1, y1, z1));
                    break;
                    
                case 27:
                    System.out.println("Задача 7 - Двойная сумма:");
                    System.out.print("Введите первое число: ");
                    int x2 = scanner.nextInt();
                    System.out.print("Введите второе число: ");
                    int y2 = scanner.nextInt();
                    System.out.println("sum2(" + x2 + ", " + y2 + "): " + lab1.sum2(x2, y2));
                    break;
                    
                case 28:
                    System.out.println("Задача 8 - Возраст:");
                    System.out.print("Введите возраст: ");
                    int ageInput = scanner.nextInt();
                    System.out.println("age(" + ageInput + "): " + lab1.age(ageInput));
                    break;
                    
                case 29:
                    System.out.println("Задача 9 - День недели:");
                    System.out.print("Введите номер дня недели (1-7): ");
                    int dayNum = scanner.nextInt();
                    System.out.println("day(" + dayNum + "): " + lab1.day(dayNum));
                    break;
                
                // Задание 3
                case 36:
                    System.out.println("Задача 6 - Одинаковость:");
                    System.out.print("Введите число: ");
                    int numInput = scanner.nextInt();
                    System.out.println("equalNum(" + numInput + "): " + lab1.equalNum(numInput));
                    break;
                    
                case 37:
                    System.out.println("Задача 7 - Квадрат:");
                    System.out.print("Введите размер квадрата: ");
                    int size1 = scanner.nextInt();
                    System.out.println("Квадрат " + size1 + "x" + size1 + ":");
                    lab1.square(size1);
                    break;
                    
                case 38:
                    System.out.println("Задача 8 - Левый треугольник:");
                    System.out.print("Введите высоту треугольника: ");
                    int height1 = scanner.nextInt();
                    System.out.println("Треугольник высотой " + height1 + ":");
                    lab1.leftTriangle(height1);
                    break;
                    
                case 39:
                    System.out.println("Задача 9 - Правый треугольник:");
                    System.out.print("Введите высоту треугольника: ");
                    int height2 = scanner.nextInt();
                    System.out.println("Треугольник высотой " + height2 + ":");
                    lab1.rightTriangle(height2);
                    break;
                    
                case 310:
                    System.out.println("Задача 10 - Угадайка:");
                    lab1.guessGame();
                    break;
                
                // Задание 4
                case 46:
                    System.out.println("Задача 6 - Реверс:");
                    int[] arr1 = lab1.getIntArrayInput(scanner, "Введите размер массива: ");
                    System.out.println("Исходный массив: " + Arrays.toString(arr1));
                    lab1.reverse(arr1);
                    System.out.println("После reverse: " + Arrays.toString(arr1));
                    break;
                    
                case 47:
                    System.out.println("Задача 7 - Возвратный реверс:");
                    int[] arr2 = lab1.getIntArrayInput(scanner, "Введите размер массива: ");
                    int[] reversed = lab1.reverseBack(arr2);
                    System.out.println("Исходный массив: " + Arrays.toString(arr2));
                    System.out.println("После reverseBack: " + Arrays.toString(reversed));
                    break;
                    
                case 48:
                    System.out.println("Задача 8 - Объединение:");
                    System.out.println("Первый массив:");
                    int[] arr3 = lab1.getIntArrayInput(scanner, "Введите размер первого массива: ");
                    System.out.println("Второй массив:");
                    int[] arr4 = lab1.getIntArrayInput(scanner, "Введите размер второго массива: ");
                    int[] concatenated = lab1.concat(arr3, arr4);
                    System.out.println("arr1: " + Arrays.toString(arr3));
                    System.out.println("arr2: " + Arrays.toString(arr4));
                    System.out.println("concat: " + Arrays.toString(concatenated));
                    break;
                    
                case 49:
                    System.out.println("Задача 9 - Все вхождения:");
                    int[] arr5 = lab1.getIntArrayInput(scanner, "Введите размер массива: ");
                    System.out.print("Введите число для поиска: ");
                    int searchNum = scanner.nextInt();
                    int[] found = lab1.findAll(arr5, searchNum);
                    System.out.println("Массив: " + Arrays.toString(arr5));
                    System.out.println("Индексы числа " + searchNum + ": " + Arrays.toString(found));
                    break;
                    
                case 410:
                    System.out.println("Задача 10 - Удалить негатив:");
                    int[] arr6 = lab1.getIntArrayInput(scanner, "Введите размер массива: ");
                    int[] positive = lab1.deleteNegative(arr6);
                    System.out.println("Исходный массив: " + Arrays.toString(arr6));
                    System.out.println("Без отрицательных: " + Arrays.toString(positive));
                    break;
                    
                default:
                    System.out.println("Неверный выбор! Попробуйте снова.");
                    break;
            }
            
            System.out.println("\n" + "=" .repeat(50));
            System.out.print("Нажмите Enter для продолжения...");
            scanner.nextLine(); // очистка буфера
            scanner.nextLine(); // ожидание нажатия Enter
        }
        
        scanner.close();
    }
}