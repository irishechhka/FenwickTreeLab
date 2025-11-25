import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите размер массива: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Введите " + n + " элементов массива:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        FenwickTree ft = new FenwickTree(n);
        ft.build(arr);

        System.out.println("Дерево построено.");

        while (true) {
            System.out.println("\nВыберите операцию:");
            System.out.println("1 - prefixSum");
            System.out.println("2 - rangeSum");
            System.out.println("3 - get");
            System.out.println("4 - set");
            System.out.println("5 - update");
            System.out.println("6 - binSearch (lower bound по сумме)");
            System.out.println("0 - выход");

            int choice = sc.nextInt();
            if (choice == 0)
                break;

            switch (choice) {
                case 1 -> {
                    System.out.print("Введите индекс для prefixSum: ");
                    int i = sc.nextInt();
                    System.out.println("prefixSum(" + i + ") = " + ft.prefixSum(i));
                }
                case 2 -> {
                    System.out.print("Введите левый индекс: ");
                    int l = sc.nextInt();
                    System.out.print("Введите правый индекс: ");
                    int r = sc.nextInt();
                    System.out.println("rangeSum(" + l + ", " + r + ") = " + ft.rangeSum(l, r));
                }
                case 3 -> {
                    System.out.print("Введите индекс для get: ");
                    int i = sc.nextInt();
                    System.out.println("get(" + i + ") = " + ft.get(i));
                }
                case 4 -> {
                    System.out.print("Введите индекс для set: ");
                    int i = sc.nextInt();
                    System.out.print("Введите новое значение: ");
                    int val = sc.nextInt();
                    ft.set(i, val);
                    System.out.println("set выполнен.");
                }
                case 5 -> {
                    System.out.print("Введите индекс для update: ");
                    int i = sc.nextInt();
                    System.out.print("Введите delta: ");
                    int delta = sc.nextInt();
                    ft.update(i, delta);
                    System.out.println("update выполнен.");
                }
                case 6 -> {
                    System.out.print("Введите сумму для binSearch: ");
                    int s = sc.nextInt();
                    int idx = ft.binSearch(s);
                    if (idx == -1)
                        System.out.println("Нет индекса с префиксной суммой >= " + s);
                    else
                        System.out.println("Первый индекс с префиксной суммой >= " + s + " : " + idx);
                }
                default -> System.out.println("Некорректный выбор. Попробуйте снова.");
            }
        }

        sc.close();
        System.out.println("Программа завершена.");
    }
}
