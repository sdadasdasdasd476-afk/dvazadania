/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package medvedevyr_8_razdel1;

/**
 *
 * @author student
 */
public class Zadanie33 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      
        // 1. Инициализация массива (пример заполнения)
        int[] A = new int[20];
        for (int i = 0; i < A.length; i++) {
            A[i] = (int) (Math.random() * 100); // Заполняем случайными числами от 0 до 99
        }

        // Выводим массив для проверки (необязательно, но полезно для отладки)
        System.out.println("Массив A:");
        for (int i = 0; i < A.length; i++) {
            System.out.print(A[i] + " ");
        }
        System.out.println();

        // 2. Нахождение максимального и минимального элементов
        int max = A[0]; // Изначально считаем, что первый элемент - максимальный
        int min = A[0]; // Изначально считаем, что первый элемент - минимальный

        for (int i = 1; i < A.length; i++) { // Начинаем со второго элемента, т.к. первый уже рассмотрели
            if (A[i] > max) {
                max = A[i]; // Нашли элемент больше текущего максимума - обновляем максимум
            }
            if (A[i] < min) {
                min = A[i]; // Нашли элемент меньше текущего минимума - обновляем минимум
            }
        }

        // 3. Вычисление суммы
        int sum = max + min;

        // 4. Вывод результата
        System.out.println("Максимальный элемент: " + max);
        System.out.println("Минимальный элемент: " + min);
        System.out.println("Сумма максимального и минимального элементов: " + sum);
    }
}
