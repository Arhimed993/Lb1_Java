# Анянов Кирилл ИТ-4 Лабораторная №1

# Задание 1
## Задача 6
### Текст задачи
Большая буква. Дана сигнатура метода: `public bool isUpperCase (char x);` Необходимо реализовать метод таким образом, чтобы он принимал символ x и возвращал true, если это большая буква в диапазоне от 'A' до 'Z'. Пример 1: х='D' результат: true Пример 2: х='q' результат: false
### Алгоритм решения
public class Task1_6 {
    public static boolean isUpperCase(char x) {
        return x >= 'A' && x <= 'Z';
    }
    
    public static void main(String[] args) {
        System.out.println("isUpperCase('D'): " + isUpperCase('D'));
        System.out.println("isUpperCase('q'): " + isUpperCase('q'));
    }
}

## Задача 7
### Текст задачи
Диапазон. Дана сигнатура метода: `public bool isInRange (int a, int b, int num);` Метод принимает левую и правую границу (a и b) некоторого числового диапазона. Необходимо реализовать метод таким образом, чтобы он возвращал true, если num входит в указанный диапазон (включая границы). Обратите внимание, что отношение a и b заранее неизвестно (неясно кто из них больше, а кто меньше) Пример 1: a=5 b=1 num=3 результат: true Пример 2: a=2 b=15 num=33 результат: false
### Алгоритм решения
public class Task1_7 {
    public static boolean isInRange(int a, int b, int num) {
        int min = Math.min(a, b);
        int max = Math.max(a, b);
        return num >= min && num <= max;
    }
    
    public static void main(String[] args) {
        System.out.println("isInRange(5, 1, 3): " + isInRange(5, 1, 3));
        System.out.println("isInRange(2, 15, 33): " + isInRange(2, 15, 33));
    }
}

## Задача 8
### Текст задачи
Делитель. Дана сигнатура метода: `public bool isDivisor (int a, int b);` Необходимо реализовать метод таким образом, чтобы он возвращал true, если любое из принятых чисел делит другое нацело. Пример 1: a=3 b=6 результат: true Пример 2: a=2 b=15 результат: false
### Алгоритм решения
public class Task1_8 {
    public static boolean isDivisor(int a, int b) {
        return (a != 0 && b % a == 0) || (b != 0 && a % b == 0);
    }
    
    public static void main(String[] args) {
        System.out.println("isDivisor(3, 6): " + isDivisor(3, 6));
        System.out.println("isDivisor(2, 15): " + isDivisor(2, 15));
    }
}

## Задача 9
### Текст задачи
Равенство. Дана сигнатура метода: `public bool isEqual(int a, int b, int c);` Необходимо реализовать метод таким образом, чтобы он возвращал true, если все три полученных методом числа равны Пример 1: a=3 b=3 c=3 результат: true Пример 2: a=2 b=15 c=2 результат: false
### Алгоритм решения
public class Task1_9 {
    public static boolean isEqual(int a, int b, int c) {
        return a == b && b == c;
    }
    
    public static void main(String[] args) {
        System.out.println("isEqual(3, 3, 3): " + isEqual(3, 3, 3));
        System.out.println("isEqual(2, 15, 2): " + isEqual(2, 15, 2));
    }
}

## Задача 10
### Текст задачи
Многократный вызов. Дана сигнатура метода: `public int lastNumSum(int a, int b)` Необходимо реализовать метод таким образом, чтобы он считал сумму цифр двух чисел из разряда единиц. Выполните с его помощью последовательное сложение пяти чисел и результат выведите на экран. Постарайтесь выполнить задачу, используя минимально возможное количество вспомогательных переменных. Пример: 5+11 это 6 6+123 это 9 9+14 это 13 13+1 это 4 Итого 4
### Алгоритм решения
public class Task1_10 {
    public static int lastNumSum(int a, int b) {
        return (a % 10) + (b % 10);
    }
    
    public static void main(String[] args) {
        int result = lastNumSum(5, 11);
        result = lastNumSum(result, 123);
        result = lastNumSum(result, 14);
        result = lastNumSum(result, 1);
        System.out.println("Многократный вызов: " + result);
    }
}

# Задание 2
## Задача 6
### Текст задачи
Тройная сумма. Дана сигнатура метода: `public bool sum3 (int x, int y, int z);` Необходимо реализовать метод таким образом, чтобы он возвращал true, если два любых числа (из трех принятых) можно сложить так, чтобы получить третье. Пример 1: х=5 у=7 z=2 результат: true Пример 2: х=8 у=-1 z=4 результат: false
### Алгоритм решения
public class Task2_6 {
    public static boolean sum3(int x, int y, int z) {
        return x + y == z || x + z == y || y + z == x;
    }
    
    public static void main(String[] args) {
        System.out.println("sum3(5, 7, 2): " + sum3(5, 7, 2));
        System.out.println("sum3(8, -1, 4): " + sum3(8, -1, 4));
    }
}

## Задача 7
### Текст задачи
Двойная сумма. Дана сигнатура метода: `public int sum2 (int x, int y);` Необходимо реализовать метод таким образом, чтобы он возвращал сумму чисел x и y. Однако, если сумма попадает в диапазон от 10 до 19, то надо вернуть число 20. Пример 1: х=5 у=7 результат: 20 Пример 2: х=8 у=-1 результат: 7
### Алгоритм решения
public class Task2_7 {
    public static int sum2(int x, int y) {
        int sum = x + y;
        return (sum >= 10 && sum <= 19) ? 20 : sum;
    }
    
    public static void main(String[] args) {
        System.out.println("sum2(5, 7): " + sum2(5, 7));
        System.out.println("sum2(8, -1): " + sum2(8, -1));
    }
}

## Задача 8
### Текст задачи
Возраст. Дана сигнатура метода: `public String age (int x);` Необходимо реализовать метод таким образом, чтобы он возвращал строку, в которой сначала будет число x, а затем одно из слов: год года лет Слово "год" добавляется, если число x заканчивается на 1, кроме числа 11. Слово "года" добавляется, если число x заканчивается на 2, 3 или 4, кроме чисел 12, 13, 14. Слово "лет" добавляется во всех остальных случаях. Подсказка: оператор % позволяет получить остаток от деления. Пример 1: х=5 результат: "5 лет" Пример 2: х=31 результат: "31 год" Пример 3: х=44 результат: "44 года"
### Алгоритм решения
public class Task2_8 {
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
    
    public static void main(String[] args) {
        System.out.println("age(5): " + age(5));
        System.out.println("age(31): " + age(31));
        System.out.println("age(44): " + age(44));
        System.out.println("age(12): " + age(12));
    }
}

## Задача 9
### Текст задачи
День недели. Дана сигнатура метода: `public String day (int x);` Метод принимает число x, обозначающее день недели. Необходимо реализовать метод таким образом, чтобы он возвращал строку, которая будет обозначать текущий день недели, где 1- это понедельник, а 7 – воскресенье. Если число не от 1 до 7 то верните текст "это не день недели". Вместо if в данной задаче используйте switch. Пример: х=5 результат: "пятница"
### Алгоритм решения
public class Task2_9 {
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
    
    public static void main(String[] args) {
        System.out.println("day(5): " + day(5));
        System.out.println("day(1): " + day(1));
        System.out.println("day(8): " + day(8));
    }
}

## Задача 10
### Текст задачи
Вывод дней недели. Дана сигнатура метода: `public void printDays (String x);` В качестве параметра метод принимает строку, в которой записано название дня недели. Необходимо реализовать метод таким образом, чтобы он выводил на экран название переданного в него дня и всех последующих до конца недели дней. Если в качестве строки передан не день, то выводится текст "это не день недели". Первый день понедельник, последний – воскресенье. Вместо if в данной задаче используйте switch. Пример 1: х="четверг" результат: четверг пятница суббота воскресенье Пример 2: х="чг" результат: это не день недели
### Алгоритм решения
public class Task2_10 {
    public static void printDays(String x) {
        switch (x) {
            case "понедельник":
                System.out.print("понедельник ");
            case "вторник":
                System.out.print("вторник ");
            case "среда":
                System.out.print("среда ");
            case "четверг":
                System.out.print("четверг ");
            case "пятница":
                System.out.print("пятница ");
            case "суббота":
                System.out.print("суббота ");
            case "воскресенье":
                System.out.print("воскресенье");
                break;
            default:
                System.out.print("это не день недели");
        }
        System.out.println();
    }
    
    public static void main(String[] args) {
        System.out.print("printDays(\"четверг\"): ");
        printDays("четверг");
        System.out.print("printDays(\"чг\"): ");
        printDays("чг");
    }
}

# Задание 3
## Задача 6
### Текст задачи
Одинаковость. Дана сигнатура метода: `public bool equalNum (int x);` Необходимо реализовать метод таким образом, чтобы он возвращал true, если все знаки числа одинаковы, и false в ином случае. Подсказки: int x=123%10; // х будет иметь значение 3 int y=123/10; // у будет иметь значение 12 Пример 1: x=1111 результат: true Пример 2: x=1211 результат: false
### Алгоритм решения
public class Task3_6 {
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
    
    public static void main(String[] args) {
        System.out.println("equalNum(1111): " + equalNum(1111));
        System.out.println("equalNum(1211): " + equalNum(1211));
        System.out.println("equalNum(7): " + equalNum(7));
    }
}

## Задача 7
### Текст задачи
Квадрат. Дана сигнатура метода: `public void square (int x);` Необходимо реализовать метод таким образом, чтобы он выводил на экран квадрат из символов "*" размером x, у которого x символов в ряд и x символов в высоту. Пример 1: x=2 результат: ** ** Пример 2: x=4 результат: **** **** **** ****
### Алгоритм решения
public class Task3_7 {
    public static void square(int x) {
        for (int i = 0; i < x; i++) {
            for (int j = 0; j < x; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
    public static void main(String[] args) {
        System.out.println("square(3):");
        square(3);
        System.out.println("square(4):");
        square(4);
    }
}

## Задача 8
### Текст задачи
Левый треугольник. Дана сигнатура метода: `public void leftTriangle (int x);` Необходимо реализовать метод таким образом, чтобы он выводил на экран треугольник из символов '*' у которого x символов в высоту, а количество символов в ряду совпадает с номером строки. Пример 1: x=2 результат: * ** Пример 2: x=4 результат: * ** *** ****
### Алгоритм решения
public class Task3_8 {
    public static void leftTriangle(int x) {
        for (int i = 1; i <= x; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
    public static void main(String[] args) {
        System.out.println("leftTriangle(4):");
        leftTriangle(4);
        System.out.println("leftTriangle(2):");
        leftTriangle(2);
    }
}

## Задача 9
### Текст задачи
Правый треугольник. Дана сигнатура метода: `public void rightTriangle (int x);` Необходимо реализовать метод таким образом, чтобы он выводил на экран треугольник из символов '*' у которого х символов в высоту, а количество символов в ряду совпадает с номером строки, при этом треугольник выровнен по правому краю. Подсказка: перед символами '*' следует выводить необходимое количество пробелов. Пример 1: х=3 результат:   *  ** *** Пример 2: х=4 результат:    *   **  *** ****
### Алгоритм решения
public class Task3_9 {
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
    
    public static void main(String[] args) {
        System.out.println("rightTriangle(3):");
        rightTriangle(3);
        System.out.println("rightTriangle(4):");
        rightTriangle(4);
    }
}

## Задача 10
### Текст задачи
Угадайка. Дана сигнатура метода: `public void guessGame()` Необходимо реализовать метод таким образом, чтобы он генерировал случайное число от 0 до 9, далее считывал с консоли введенное пользователем число и выводил, угадал ли пользователь то, что было загадано, или нет. Метод запускается до тех пор, пока пользователь не угадает число. После этого выведите на экран количество попыток, которое потребовалось пользователю, чтобы угадать число. Пример: Введите число от 0 до 9: 5 Вы не угадали, введите число от 0 до 9: 9 Вы угадали! Вы отгадали число за 2 попытки
### Алгоритм решения
import java.util.Random;
import java.util.Scanner;

public class Task3_10 {
    public static void guessGame() {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        
        int secret = random.nextInt(10);
        int attempts = 0;
        int guess;
        
        do {
            System.out.print("Введите число от 0 до 9: ");
            guess = scanner.nextInt();
            attempts++;
            
            if (guess == secret) {
                System.out.println("Вы угадали!");
            } else {
                System.out.println("Вы не угадали, введите число от 0 до 9: ");
            }
        } while (guess != secret);
        
        System.out.println("Вы отгадали число за " + attempts + " попытки");
        scanner.close();
    }
    
    public static void main(String[] args) {
        guessGame();
    }
}

# Задание 4
## Задача 6
### Текст задачи
Реверс. Дана сигнатура метода: `public void reverse (int[] arr);` Необходимо реализовать метод таким образом, чтобы он изменял массив arr. После проведенных изменений массив должен быть записан задом-наперед. Пример: arr=[1,2,3,4,5] результат: arr=[5,4,3,2,1]
### Алгоритм решения
import java.util.Arrays;

public class Task4_6 {
    public static void reverse(int[] arr) {
        for (int i = 0; i < arr.length / 2; i++) {
            int temp = arr[i];
            arr[i] = arr[arr.length - 1 - i];
            arr[arr.length - 1 - i] = temp;
        }
    }
    
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println("Исходный массив: " + Arrays.toString(arr));
        reverse(arr);
        System.out.println("После reverse: " + Arrays.toString(arr));
    }
}

## Задача 7
### Текст задачи
Возвратный реверс. Дана сигнатура метода: `public int[] reverseBack (int[] arr);` Необходимо реализовать метод таким образом, чтобы он возвращал новый массив, в котором значения массива аrr записаны задом наперед. Пример: arr=[1,2,3,4,5] результат: [5,4,3,2,1]
### Алгоритм решения
import java.util.Arrays;

public class Task4_7 {
    public static int[] reverseBack(int[] arr) {
        int[] result = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            result[i] = arr[arr.length - 1 - i];
        }
        return result;
    }
    
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int[] reversed = reverseBack(arr);
        System.out.println("Исходный массив: " + Arrays.toString(arr));
        System.out.println("После reverseBack: " + Arrays.toString(reversed));
    }
}

## Задача 8
### Текст задачи
Объединение. Дана сигнатура метода: `public int[] concat (int[] arr1,int[] arr2);` Необходимо реализовать метод таким образом, чтобы он возвращал новый массив, в котором сначала идут элементы первого массива (arr1), а затем второго (arr2). Пример: arr1=[1,2,3] arr2=[7,8,9] результат: [1,2,3,7,8,9]
### Алгоритм решения
import java.util.Arrays;

public class Task4_8 {
    public static int[] concat(int[] arr1, int[] arr2) {
        int[] result = new int[arr1.length + arr2.length];
        System.arraycopy(arr1, 0, result, 0, arr1.length);
        System.arraycopy(arr2, 0, result, arr1.length, arr2.length);
        return result;
    }
    
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3};
        int[] arr2 = {7, 8, 9};
        int[] concatenated = concat(arr1, arr2);
        System.out.println("arr1: " + Arrays.toString(arr1));
        System.out.println("arr2: " + Arrays.toString(arr2));
        System.out.println("concat: " + Arrays.toString(concatenated));
    }
}

## Задача 9
### Текст задачи
Все вхождения. Дана сигнатура метода: `public int[] findAll (int[] arr, int x);` Необходимо реализовать метод таким образом, чтобы он возвращал новый массив, в котором записаны индексы всех вхождений числа x в массив arr. Пример: arr=[1,2,3,8,2,2,9] x=2 результат: [1,4,5]
### Алгоритм решения
import java.util.Arrays;

public class Task4_9 {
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
    
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 8, 2, 2, 9};
        int[] found = findAll(arr, 2);
        System.out.println("Массив: " + Arrays.toString(arr));
        System.out.println("Индексы числа 2: " + Arrays.toString(found));
    }
}

## Задача 10
### Текст задачи
Удалить негатив. Дана сигнатура метода: `public int[] deleteNegative (int[] arr);` Необходимо реализовать метод таким образом, чтобы он возвращал новый массив, в котором записаны все элементы массива arr кроме отрицательных. Пример: arr=[1,2,-3,4,-2,2,-5] результат: [1,2,4,2]
### Алгоритм решения
import java.util.Arrays;

public class Task4_10 {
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
    
    public static void main(String[] args) {
        int[] arr = {1, 2, -3, 4, -2, 2, -5};
        int[] positive = deleteNegative(arr);
        System.out.println("Исходный массив: " + Arrays.toString(arr));
        System.out.println("Без отрицательных: " + Arrays.toString(positive));
    }
}