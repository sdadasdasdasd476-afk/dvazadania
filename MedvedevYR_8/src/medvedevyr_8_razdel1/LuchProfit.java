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
public class LuchProfit {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        // 1. Инициализация массива с прибылью магазинов (пример)
        double[] profit = new double[8];
        for (int i = 0; i < profit.length; i++) {
            profit[i] = Math.random() * 10000; // Прибыль от 0 до 10000 (пример)
        }

        // Вывод массива для проверки (необязательно)
        System.out.println("Прибыль магазинов:");
        for (int i = 0; i < profit.length; i++) {
            System.out.printf("Магазин %d: %.2f\n", i + 1, profit[i]); // Вывод с двумя знаками после запятой
        }

        // 2. Вычисление общей прибыли
        double totalProfit = 0;
        for (double p : profit) { // Улучшенный цикл for для перебора элементов массива
            totalProfit += p;
        }
        System.out.printf("\nОбщая прибыль фирмы: %.2f\n", totalProfit);

        // 3. Поиск магазина с максимальной и минимальной прибылью
        int maxProfitIndex = 0;
        int minProfitIndex = 0;

        for (int i = 1; i < profit.length; i++) {
            if (profit[i] > profit[maxProfitIndex]) {
                maxProfitIndex = i;
            }
            if (profit[i] < profit[minProfitIndex]) {
                minProfitIndex = i;
            }
        }

        System.out.println("\nМагазин с максимальной прибылью: " + (maxProfitIndex + 1) + " (прибыль: " + String.format("%.2f",profit[maxProfitIndex]) + ")");
        System.out.println("Магазин с минимальной прибылью: " + (minProfitIndex + 1) + " (прибыль: " + String.format("%.2f",profit[minProfitIndex]) + ")");


        // 4. Вычисление среднего значения прибыли
        double averageProfit = totalProfit / profit.length;
        System.out.printf("\nСреднее значение прибыли: %.2f\n", averageProfit);
    }
}