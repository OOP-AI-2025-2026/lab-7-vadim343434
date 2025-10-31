package ua.opnu;

import java.util.function.Predicate;
import java.util.function.Consumer;
import java.util.function.IntPredicate;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import java.util.function.Function;

public class Main {
    public static void main(String[] args) {

        // ---------------------------------------------------
        // Завдання 1.
        // Написати предикат, який повертає true,
        // якщо число є простим.
        // ---------------------------------------------------

        Predicate isPrime = o -> {
            int n = (int) o;

            if (n <= 1) {
                return false;
            }

            if (n == 2) {
                return true;
            }

            if (n % 2 == 0) {
                return false;
            }

            for (int i = 3; i * i <= n; i += 2) {
                if (n % i == 0) {
                    return false;
                }
            }

            return true;
        };

        System.out.println("Результати перевірки простих чисел:");
        System.out.println(isPrime.test(2));    // true
        System.out.println(isPrime.test(4));    // false
        System.out.println(isPrime.test(13));   // true
        System.out.println(isPrime.test(25));   // false
        System.out.println(isPrime.test(29));   // true


        // ---------------------------------------------------
        // Завдання 2.
        // Клас Student (name, group, marks),
        // метод фільтрації за предикатом: має борги (оцінка < 60).
        // ---------------------------------------------------

        Student[] students = new Student[] {
                new Student("Іванов Петро",   "IP-11", new int[] {95, 82, 74}),
                new Student("Петров Іван",    "IP-11", new int[] {59, 88, 70}),  // борг
                new Student("Сидоренко Анна", "IP-12", new int[] {100, 91, 85}),
                new Student("Коваленко Олег", "IP-12", new int[] {45, 61, 73})   // борг
        };

        Predicate hasDebt = o -> {
            Student s = (Student) o;
            int[] m = s.getMarks();

            for (int i = 0; i < m.length; i++) {
                if (m[i] < 60) {
                    return true;
                }
            }

            return false;
        };

        Student[] debtors = filterStudents(students, hasDebt);

        System.out.println("\nСтуденти з заборгованостями:");
        for (int i = 0; i < debtors.length; i++) {
            System.out.println(debtors[i].getName() + " (" + debtors[i].getGroup() + ")");
        }


        // ---------------------------------------------------
        // Завдання 3.
        // Метод фільтрації з двома умовами.
        // ---------------------------------------------------

        Predicate noDebt = o -> {
            Student s = (Student) o;
            int[] m = s.getMarks();

            for (int i = 0; i < m.length; i++) {
                if (m[i] < 60) {
                    return false;
                }
            }

            return true;
        };

        Predicate inGroupIP11 = o -> {
            Student s = (Student) o;
            if ("IP-11".equals(s.getGroup())) {
                return true;
            }
            return false;
        };

        Student[] goodIP11 = filterStudents(students, noDebt, inGroupIP11);

        System.out.println("\nСтуденти з групи IP-11 без заборгованостей:");
        for (int i = 0; i < goodIP11.length; i++) {
            System.out.println(goodIP11[i].getName() + " (" + goodIP11[i].getGroup() + ")");
        }


        // ---------------------------------------------------
        // Завдання 4.
        // Consumer<Student>, який виводить ПРІЗВИЩЕ + ІМ'Я.
        // ---------------------------------------------------

        Consumer printSurnamePlusName = o -> {
            Student s = (Student) o;
            String[] parts = s.getName().trim().split("\\s+", 2);

            String surname = "";
            String name = "";

            if (parts.length > 0) {
                surname = parts[0].toUpperCase();
            }

            if (parts.length > 1) {
                name = parts[1];
            }

            System.out.println(surname + " + " + name);
        };

        System.out.println("\nВиведення студентів (ПРІЗВИЩЕ + ІМ'Я):");
        forEach(students, printSurnamePlusName);


        // ---------------------------------------------------
        // Завдання 5.
        // Метод applyIf: приймає масив чисел, IntPredicate та IntConsumer.
        // Якщо умова виконується — застосовує дію.
        // ---------------------------------------------------

        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        IntPredicate even = x -> {
            if (x % 2 == 0) {
                return true;
            }
            return false;
        };

        IntConsumer print = x -> {
            System.out.println("Число: " + x);
        };

        System.out.println("\nПарні числа:");
        applyIf(numbers, even, print);


        // ---------------------------------------------------
        // Завдання 6.
        // Function<Integer, Integer> — обчислити 2^n.
        // ---------------------------------------------------

        Function powerOfTwo = o -> {
            int n = (int) o;
            int result = 1;

            if (n < 0) {
                return 0;
            }

            for (int i = 0; i < n; i++) {
                result = result * 2;
            }

            return result;
        };

        System.out.println("\nОбчислення 2^n для чисел 0..5:");
        for (int i = 0; i <= 5; i++) {
            System.out.println("2^" + i + " = " + powerOfTwo.apply(i));
        }


        // ---------------------------------------------------
        // Завдання 7.
        // Function<Integer, String> — перетворити цифри у слова.
        // ---------------------------------------------------

        String[] words = {
                "нуль", "один", "два", "три", "чотири",
                "п'ять", "шість", "сім", "вісім", "дев'ять"
        };

        Function digitToWord = o -> {
            int d = (int) o;

            if (d >= 0 && d <= 9) {
                return words[d];
            } else {
                return "невідомо";
            }
        };

        int[] digits = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};

        System.out.println("\nЦифри словами:");
        for (int i = 0; i < digits.length; i++) {
            System.out.println(digits[i] + " -> " + digitToWord.apply(digits[i]));
        }
    }

    // Метод фільтрації за одним предикатом
    static Student[] filterStudents(Student[] input, Predicate p) {
        Student[] result = new Student[input.length];
        int counter = 0;

        for (Student s : input) {
            if (p.test(s)) {
                result[counter] = s;
                counter++;
            }
        }

        Student[] out = new Student[counter];
        for (int i = 0; i < counter; i++) {
            out[i] = result[i];
        }

        return out;
    }

    // Метод фільтрації за двома предикатами
    static Student[] filterStudents(Student[] input, Predicate p1, Predicate p2) {
        Student[] result = new Student[input.length];
        int counter = 0;

        for (Student s : input) {
            if (p1.test(s) && p2.test(s)) {
                result[counter] = s;
                counter++;
            }
        }

        Student[] out = new Student[counter];
        for (int i = 0; i < counter; i++) {
            out[i] = result[i];
        }

        return out;
    }

    // Метод forEach для масиву студентів і Consumer
    static void forEach(Student[] arr, Consumer action) {
        for (Student s : arr) {
            action.accept(s);
        }
    }

    // Метод applyIf для масиву int, IntPredicate і IntConsumer
    static void applyIf(int[] arr, IntPredicate cond, IntConsumer action) {
        for (int i = 0; i < arr.length; i++) {
            if (cond.test(arr[i])) {
                action.accept(arr[i]);
            }
        }
    }
}
