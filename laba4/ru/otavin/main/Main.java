import ru.otavin.inputcheck.*;
import ru.otavin.taskclasses.Classes.*;
import ru.otavin.taskclasses.Interfaces.*;
import java.util.*;

class Main {
    Scanner sc = new Scanner(System.in, "Cp866");
    
    public static <T> void takeFromBox(Box<T> box) {
        T value = box.get();
        System.out.println("Из коробки достали: " + value);
    }

    public static void main(String[] args){
        InputCheck obj = new InputCheck();

        System.out.print("==Box Task==\n");
        Box<?> box1;

        int choice = 0;
        while (choice < 1 || choice > 7) {
            System.out.println("1 - Integer");
            System.out.println("2 - String");
            System.out.println("3 - Double");
            System.out.println("4 - Float");
            System.out.println("5 - Long");
            System.out.println("6 - Boolean");
            System.out.println("7 - Char");
            System.out.print("Выберите тип: ");

            choice = obj.read_Int();
            if (choice < 1 || choice > 7) {
                System.out.println("Ошибка: выберите число от 1 до 7.");
            }
        }
        switch (choice) {
            case 1:
                Box<Integer> b1 = new Box<>();
                System.out.print("Введите Integer: ");
                b1.put(obj.read_Int());
                box1 = b1;
                break;

            case 2:
                Box<String> b2 = new Box<>();
                System.out.print("Введите String: ");
                b2.put(obj.read_wordString());
                box1 = b2;
                break;

            case 3:
                Box<Double> b3 = new Box<>();
                System.out.print("Введите Double: ");
                b3.put(obj.read_Double());
                box1 = b3;
                break;

            case 4:
                Box<Float> b4 = new Box<>();
                System.out.print("Введите Float: ");
                b4.put(obj.read_Float());
                box1 = b4;
                break;

            case 5:
                Box<Long> b5 = new Box<>();
                System.out.print("Введите Long: ");
                b5.put(obj.read_Long());
                box1 = b5;
                break;

            case 6:
                Box<Boolean> b6 = new Box<>();
                System.out.print("Введите true или false: ");
                b6.put(obj.read_Boolean());
                box1 = b6;
                break;

            case 7:
                Box<Character> b7 = new Box<>();
                System.out.print("Введите символ: ");
                b7.put(obj.read_Char());
                box1 = b7;
                break;

            default:
                return;
        }
    
        System.out.print("достать из коробки? (y/n): ");
        String answer = obj.read_wordString();
        if (answer.equals("y")) {
            takeFromBox(box1);
        }
        System.out.println("Коробка1 пуста: " + box1.isEmpty());

        // =================================================================================================

        System.out.print("==Comparable Task==\n");

        Box<?> box2;
        int choice1 = 0;
        while (choice1 < 1 || choice1 > 7) {
            System.out.println("1 - Integer");
            System.out.println("2 - String");
            System.out.println("3 - Double");
            System.out.println("4 - Float");
            System.out.println("5 - Long");
            System.out.println("6 - Boolean");
            System.out.println("7 - Char");
            System.out.print("Выберите тип: ");

            choice1 = obj.read_Int();
            if (choice1 < 1 || choice1 > 7) {
                System.out.println("Ошибка: выберите число от 1 до 7.");
            }
        }
        switch (choice1) {
            case 1:
                Box<Integer> b1 = new Box<>();
                System.out.print("Введите Integer: ");
                b1.put(obj.read_Int());
                box2 = b1;
                break;

            case 2:
                Box<String> b2 = new Box<>();
                System.out.print("Введите String: ");
                b2.put(obj.read_wordString());
                box2 = b2;
                break;

            case 3:
                Box<Double> b3 = new Box<>();
                System.out.print("Введите Double: ");
                b3.put(obj.read_Double());
                box2 = b3;
                break;

            case 4:
                Box<Float> b4 = new Box<>();
                System.out.print("Введите Float: ");
                b4.put(obj.read_Float());
                box2 = b4;
                break;

            case 5:
                Box<Long> b5 = new Box<>();
                System.out.print("Введите Long: ");
                b5.put(obj.read_Long());
                box2 = b5;
                break;

            case 6:
                Box<Boolean> b6 = new Box<>();
                System.out.print("Введите true или false: ");
                b6.put(obj.read_Boolean());
                box2 = b6;
                break;

            case 7:
                Box<Character> b7 = new Box<>();
                System.out.print("Введите символ: ");
                b7.put(obj.read_Char());
                box2 = b7;
                break;

            default:
                return;
        }
        System.out.print("достать из коробки? (y/n): ");
        answer = obj.read_wordString();
        if (answer.equals("y")) {
            takeFromBox(box2);
        }
        System.out.println("Коробка2 пуста: " + box2.isEmpty());

        System.out.println("\nПервая " + box1);
        System.out.println("Вторая " + box2);

        System.out.println("Результат сравнения: " + box1.Compare(box2));


        // =================================================================================================

        System.out.print("\n==Maximum Task==\n");

        Box<Integer> box3 = new Box<>();
        box3.put(10);
        Box<Double> box4 = new Box<>();
        box4.put(25.5);
        Box<Float> box5 = new Box<>();
        box5.put(7.5f);
        Box<Integer> box6 = new Box<>();
        // Коробка пустая
        double max = BoxUtils.findMax(box3, box4, box5, box6);
        System.out.println("Коробки: " + box3.peek() + ", " + box4.peek() + ", " + box5.peek() + ", " + box6.peek());
        System.out.println("Максимальное значение: " + max);


        System.out.print("Введите количество коробок: ");
        int count = obj.read_Int();
        Box<? extends Number>[] boxes = new Box[count];

        for (int i = 0; i < count; i++) {
            
            int choice3 = 0;
            while (choice3 < 1 || choice3 > 5) {
                System.out.println("1 - Integer");
                System.out.println("2 - Double");
                System.out.println("3 - Float");
                System.out.println("4 - Long");
                System.out.println("5 - Empty");
                System.out.print("Выберите тип: ");

                choice3 = obj.read_Int();
                if (choice3 < 1 || choice3 > 5) {
                    System.out.println("Ошибка: выберите число от 1 до 5.");
                }
            }
            switch (choice3) {
                case 1:
                    Box<Integer> b1 = new Box<>();
                    System.out.print("Введите Integer: ");
                    b1.put(obj.read_Int());
                    boxes[i] = b1;
                    break;

                case 2:
                    Box<Double> b3 = new Box<>();
                    System.out.print("Введите Double: ");
                    b3.put(obj.read_Double());
                    boxes[i] = b3;
                    break;

                case 3:
                    Box<Float> b4 = new Box<>();
                    System.out.print("Введите Float: ");
                    b4.put(obj.read_Float());
                    boxes[i] = b4;
                    break;

                case 4:
                    Box<Long> b5 = new Box<>();
                    System.out.print("Введите Long: ");
                    b5.put(obj.read_Long());
                    boxes[i] = b5;
                    break;

                case 5:
                    boxes[i] = new Box<Number>();
                    break;

                default:
                    return;
            }
        }

        double max2 = BoxUtils.findMax(boxes);

        System.out.println("\nМаксимальное значение: " + max2);


        // =================================================================================================

        System.out.print("\n==Function Task==\n");

        System.out.println("1. Длина строк");
        List<String> words = Arrays.asList("qwerty", "asdfg", "zx");
        System.out.println("Строки: " + words);
        List<Integer> lengths = ListUtils.map(words, new Function<String, Integer>() {
            public Integer apply(String s) {
                return s.length();
            }
        });
        System.out.println("Длины строк: " + lengths);


        List<String> words2 = new ArrayList<>();
        System.out.print("Введите количество строк: ");
        int n = obj.read_Int();

        for (int i = 0; i < n; i++) {
            System.out.print("Введите строку: ");
            words2.add(obj.read_wordString());
        }

        List<Integer> lengths2 = ListUtils.map(words2, new Function<String, Integer>() {
            public Integer apply(String s) {
                return s.length();
            }
        });

        System.out.println("Длины строк: " + lengths2);


        System.out.println("\n2. Замена отрицательных чисел на положительные");
        List<Integer> numbers = Arrays.asList(1, -3, 7);
        System.out.println("Числа: " + numbers);
        List<Integer> positive = ListUtils.map(numbers, new Function<Integer, Integer>() {
            public Integer apply(Integer n) {
                return n < 0 ? -n : n;
            }
        });
        System.out.println("Числа: " + positive);

        List<Integer> numbers2 = new ArrayList<>();

        System.out.print("Введите количество чисел: ");
        int n2 = obj.read_Int();

        for (int i = 0; i < n2; i++) {
            System.out.print("Введите число: ");
            numbers2.add(obj.read_Int());
        }

        List<Integer> positive2 = ListUtils.map(numbers2, new Function<Integer, Integer>() {
            public Integer apply(Integer x) {
                return x < 0 ? -x : x;
            }
        });

        System.out.println("Результат: " + positive2);

        System.out.println("\n3. Максимум каждого массива");
        List<int[]> arrays = Arrays.asList(
            new int[]{1, 5, 3},
            new int[]{-2, 8, 4},
            new int[]{10, 7, 6}
        );

        System.out.println("Массивы: " + ListUtils.map(arrays, new Function<int[], String>() {
            public String apply(int[] arr) {
                return Arrays.toString(arr);
            }
        }));

        List<Integer> maximums = ListUtils.map(arrays, new Function<int[], Integer>() {
            public Integer apply(int[] arr) {
                int max = arr[0];

                for (int n : arr) {
                    if (n > max) {
                        max = n;
                    }
                }

                return max;
            }
        });
        System.out.println("Максимумы массивов: " + maximums);


        List<int[]> arrays2 = new ArrayList<>();

        System.out.print("Введите количество массивов: ");
        int n3 = obj.read_Int();

        for (int i = 0; i < n3; i++) {
            System.out.print("Количество элементов массива " + (i + 1) + ": ");
            int size = obj.read_Int();

            while (size <= 0) {
                System.out.print("Размер должен быть положительным. Повторите: ");
                size = obj.read_Int();
            }

            int[] arr = new int[size];
            System.out.print("Элементы: ");
            for (int j = 0; j < size; j++) {
                arr[j] = obj.read_Int();
            }

            arrays2.add(arr);
        }

        List<Integer> maximums2 = ListUtils.map(arrays2, new Function<int[], Integer>() {
            public Integer apply(int[] arr) {
                int max = arr[0];

                for (int x : arr) {
                    if (x > max) {
                        max = x;
                    }
                }

                return max;
            }
        });

        System.out.println("Максимумы массивов: " + maximums2);

        // =================================================================================================

        System.out.print("\n==Filter Task==\n");
        System.out.println("1. Фильтрация строк по длине >= 3");
        List<String> words3 = Arrays.asList("qwerty", "asdfg", "zx");
        System.out.println("Строки: " + words3);
        List<String> result1 = ListUtils.filter(words3, new Filter<String>() {
            public boolean test(String s) {
                return s.length() >= 3;
            }
        });
        System.out.println("Результат: " + result1);

        
        List<String> words4 = new ArrayList<>();
        System.out.print("Введите количество строк: ");
        int n4 = obj.read_Int();

        for (int i = 0; i < n4; i++) {
            System.out.print("Введите строку: ");
            words4.add(obj.read_wordString());
        }

        List<String> result = ListUtils.filter(words4, new Filter<String>() {
            public boolean test(String s) {
                return s.length() >= 3;
            }
        });
        System.out.println("Результат: " + result);


        System.out.println("\n2. Фильтрация чисел <= 0");
        List<Integer> numbers3 = Arrays.asList(1, -3, 7);
        System.out.println("Числа: " + numbers3);
        List<Integer> result2 = ListUtils.filter(numbers3, new Filter<Integer>() {
            public boolean test(Integer n) {
                return n <= 0;
            }
        });
        System.out.println("Результат: " + result2);


        List<Integer> numbers4 = new ArrayList<>();
        System.out.print("Введите количество чисел: ");
        int n5 = obj.read_Int();

        for (int i = 0; i < n5; i++) {
            System.out.print("Введите число: ");
            numbers4.add(obj.read_Int());
        }

        List<Integer> result4 = ListUtils.filter(numbers4, new Filter<Integer>() {
            public boolean test(Integer x) {
                return x <= 0;
            }
        });
        System.out.println("Результат: " + result4);



        System.out.println("\n3. Фильтрация массивов, содержащих только отрицательные числа");
        List<int[]> arrays3 = Arrays.asList(
            new int[]{-1, -5, 0},
            new int[]{-2, 8, -4},
            new int[]{0, -3, -6}
        );

        System.out.println("Массивы: " + ListUtils.map(arrays3, new Function<int[], String>() {
            public String apply(int[] arr) {
                return Arrays.toString(arr);
            }
        }));
        
        List<int[]> result3 = ListUtils.filter(arrays3, new Filter<int[]>() {
            public boolean test(int[] arr) {
                for (int n : arr) {
                    if (n > 0) {
                        return false;
                    }
                }
                return true;
            }
        });
        System.out.println("Подходящие массивы:");
        for (int[] arr : result3) {
            System.out.println(Arrays.toString(arr));
        }

        List<int[]> arrays4 = new ArrayList<>();

        System.out.print("Введите количество массивов: ");
        int n6 = obj.read_Int();

        for (int i = 0; i < n6; i++) {
            System.out.print("Размер массива " + (i + 1) + ": ");
            int size = obj.read_Int();

            int[] arr = new int[size];
            System.out.print("Элементы: ");
            for (int j = 0; j < size; j++) {
                arr[j] = obj.read_Int();
            }

            arrays4.add(arr);
        }

        List<int[]> result5 = ListUtils.filter(arrays4, new Filter<int[]>() {
            public boolean test(int[] arr) {
                for (int x : arr) {
                    if (x > 0) {
                        return false;
                    }
                }
                return true;
            }
        });
        System.out.println("Подходящие массивы:");
        for (int[] arr : result5) {
            System.out.println(Arrays.toString(arr));
        }



        // =================================================================================================

        System.out.print("\n==Reducer Task==\n");

        System.out.println("1. Объединение строк");
        List<String> words5 = Arrays.asList("qwerty", "asdfg", "zx");
        System.out.println("Строки: " + words5);
        String text = ListUtils.reduce(words5, new Reducer<String>() {
            public String apply(String a, String b) {
                return a + b;
            }
        }, "");
        System.out.println("Объединённая строка: " + text);

        List<String> words6 = new ArrayList<>();

        System.out.print("Введите количество строк: ");
        int n7 = obj.read_Int();

        for (int i = 0; i < n7; i++) {
            System.out.print("Введите строку: ");
            words6.add(obj.read_wordString());
        }

        String result6 = ListUtils.reduce(words6, new Reducer<String>() {
            public String apply(String a, String b) {
                return a + b;
            }
        }, "");
        System.out.println("Объединённая строка: " + result6);


        System.out.println("\n2. Сумма чисел");
        List<Integer> numbers5 = Arrays.asList(1, -3, 7);
        System.out.println("Числа: " + numbers5);

        Integer sum = ListUtils.reduce(numbers5, new Reducer<Integer>() {
            public Integer apply(Integer a, Integer b) {
                return a + b;
            }
        }, 0);
        System.out.println("Сумма чисел: " + sum);

        List<Integer> numbers6 = new ArrayList<>();
        System.out.print("Введите количество чисел: ");
        int n8 = obj.read_Int();
        System.out.print("Введите числa: ");
        for (int i = 0; i < n8; i++) {
            numbers6.add(obj.read_Int());
        }

        Integer result7 = ListUtils.reduce(numbers6, new Reducer<Integer>() {
            public Integer apply(Integer a, Integer b) {
                return a + b;
            }
        }, 0);
        System.out.println("Сумма: " + result7);


        System.out.println("\n3. Общее количество элементов во вложенных списках");
        List<List<Integer>> lists = Arrays.asList(
            Arrays.asList(1, 2, 3),
            Arrays.asList(4, 5),
            Arrays.asList(6, 7, 8, 9)
        );
        System.out.println("Вложенные списки: " + lists);
        List<Integer> combined = ListUtils.reduce(lists, new Reducer<List<Integer>>() {
            public List<Integer> apply(List<Integer> a, List<Integer> b) {
                List<Integer> result = new ArrayList<>(a);
                result.addAll(b);
                return result;
            }
        }, new ArrayList<Integer>());
        System.out.println("Общее количество элементов: " + combined.size());

        List<List<Integer>> lists2 = new ArrayList<>();

        System.out.print("Введите количество списков: ");
        int n9 = obj.read_Int();

        for (int i = 0; i < n9; i++) {
            System.out.print("Количество элементов списка " + (i + 1) + ": ");
            int size = obj.read_Int();

            List<Integer> list = new ArrayList<>();
            System.out.print("Введите числа: ");
            for (int j = 0; j < size; j++) {
                list.add(obj.read_Int());
            }
            lists2.add(list);
        }

        List<Integer> result8 = ListUtils.reduce(lists2, new Reducer<List<Integer>>() {
            public List<Integer> apply(List<Integer> a, List<Integer> b) {
                List<Integer> combined = new ArrayList<>(a);
                combined.addAll(b);
                return combined;
            }
        }, new ArrayList<Integer>());
        System.out.println("\nОбщее количество элементов: " + result8.size());


        // =================================================================================================

        System.out.print("\n==Collecter Task==\n");

        System.out.println("1. Разделение чисел на положительные и отрицательные");
        List<Integer> numbers7 = Arrays.asList(1, -3, 7);
        System.out.println("Числа: " + numbers7);
        Creator<List<List<Integer>>> creator1 = new Creator<List<List<Integer>>>() {
            public List<List<Integer>> create() {
                List<List<Integer>> lists = new ArrayList<>();
                lists.add(new ArrayList<Integer>());
                lists.add(new ArrayList<Integer>());
                return lists;
            }
        };

        Adder<Integer, List<List<Integer>>> adder1 = new Adder<Integer, List<List<Integer>>>() {
            public void add(List<List<Integer>> lists, Integer n) {
                if (n > 0) {
                    lists.get(0).add(n);
                } else if (n < 0) {
                    lists.get(1).add(n);
                }
            }
        };
        List<List<Integer>> result9 = ListUtils.collect(numbers7, creator1, adder1);
        System.out.println("Результат: " + result9);

        List<Integer> numbers8 = new ArrayList<>();
        System.out.print("Введите количество чисел: ");
        int n10 = obj.read_Int();
        System.out.println("Введите числа: ");
        for (int i = 0; i < n10; i++) {
            numbers8.add(obj.read_Int());
        }
        List<List<Integer>> result12 = ListUtils.collect(numbers8, creator1, adder1);
        System.out.println("Результат: " + result12);


        System.out.println("\n2. Группировка строк по длине");
        List<String> words7 = Arrays.asList("qwerty", "asdfg", "zx", "qw");
        System.out.println("Строки: " + words7);
        Creator<Map<Integer, List<String>>> creator2 = new Creator<Map<Integer, List<String>>>() {
            public Map<Integer, List<String>> create() {
                return new HashMap<Integer, List<String>>();
            }
        };
        Adder<String, Map<Integer, List<String>>> adder2 = new Adder<String, Map<Integer, List<String>>>() {
            public void add(Map<Integer, List<String>> map, String s) {
                int length = s.length();

                if (!map.containsKey(length)) {
                    map.put(length, new ArrayList<String>());
                }
                map.get(length).add(s);
            }
        };
        Map<Integer, List<String>> result10 = ListUtils.collect(words7, creator2, adder2);
        System.out.println("Результат: " + result10);

        List<String> words9 = new ArrayList<>();
        System.out.print("Введите количество строк: ");
        int n11 = obj.read_Int();
        for (int i = 0; i < n11; i++) {
            System.out.print("Введите строку: ");
            words9.add(obj.read_wordString());
        }
        Map<Integer, List<String>> result13 = ListUtils.collect(words9, creator2, adder2);
        System.out.println("Результат: " + result13);


        System.out.println("\n3. Удаление повторяющихся строк");
        List<String> words8 = Arrays.asList("qwerty", "asdfg", "qwerty", "qw");
        System.out.println("Строки: " + words8);
        Creator<Set<String>> creator3 = new Creator<Set<String>>() {
            public Set<String> create() {
                return new HashSet<String>();
            }
        };
        Adder<String, Set<String>> adder3 = new Adder<String, Set<String>>() {
            public void add(Set<String> set, String s) {
                set.add(s);
            }
        };
        Set<String> result11 = ListUtils.collect(words8, creator3, adder3);
        System.out.println("Результат: " + result11);

        List<String> words10 = new ArrayList<>();
        System.out.print("Введите количество строк: ");
        int n12 = obj.read_Int();
        for (int i = 0; i < n12; i++) {
            System.out.print("Введите строку: ");
            words10.add(obj.read_wordString());
        }
        Set<String> result14 = ListUtils.collect(words10, creator3, adder3);
        System.out.println("Результат: " + result14);

        System.out.print("\n==The end==");
        
    }
}