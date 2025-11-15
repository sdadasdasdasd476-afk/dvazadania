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
public class Zadanie8 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5, 6, 7, 8}; // Пример массива (2n = 8, n = 4)

        // Проверка, что длина массива четная
        if (array.length % 2 != 0) {
            System.out.println("Длина массива должна быть четной (2n).");
            return; // Завершаем программу, если условие не выполнено
        }

        long sumOfSquares = 0; // Используем long, чтобы избежать переполнения при больших значениях
        long sumOfCubes = 0;

        for (int i = 0; i < array.length; i++) {
            if (i % 2 == 0) { // Четный индекс
                sumOfSquares += (long) array[i] * array[i]; // Квадрат и преобразование в long
            } else { // Нечетный индекс
                sumOfCubes += (long) array[i] * array[i] * array[i]; // Куб и преобразование в long
            }
        }

        System.out.println("Сумма квадратов элементов с четными индексами: " + sumOfSquares);
        System.out.println("Сумма кубов элементов с нечетными индексами: " + sumOfCubes);
    }
    
}
