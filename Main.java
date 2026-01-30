public class Main{
    public static void main(String[] args){
        //FIRST QUESTION//
        String studentName = "Jennie";
        int[] marks = new int[5];
        marks[0] = 85;
        marks[1] = 78;
        marks[2] = 90;
        marks[3] = 66;
        marks[4] = 72;
        System.out.println("Marks:");
        for (int i = 0; i < marks.length; i++) {
            System.out.println(marks[i]);
        }
        int total = 0;
        for (int i = 0; i < marks.length; i++) {
            total += marks[i];
        }
        double average = total / 5.0;
        String result;
        if (average >= 80) {
            result = "Excellent";
        } else if (average >= 70) {
            result = "Good";
        } else if (average >= 50) {
            result = "Pass";
        } else {
            result = "Fail";
        }
        System.out.println("\nStudent Name: " + studentName);
        System.out.println("Average: " + average);
        System.out.println("Result: " + result);
        
        //SECOND QUESTION//
        int[] numbers = {12, 7, 9, 20, 5};
        int evenCount = 0;
        int oddCount = 0;
        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
            if (numbers[i] % 2 == 0) {
                System.out.println("Even");
                evenCount++;
            } else {
                System.out.println("Odd");
                oddCount++;
            }
        }
        System.out.println("\nTotal Even Numbers: " + evenCount);
        System.out.println("Total Odd Numbers: " + oddCount);
        //THIRD QUESTION//
        int[] temperatures = {28, 22, 14, 30, 18, 10, 26};
        int hotDays = 0;
        for (int i = 0; i < temperatures.length; i++) {
            System.out.println("Temperature: " + temperatures[i]);
            if (temperatures[i] > 25) {
                System.out.println("Hot day");
                hotDays++;
            } else if (temperatures[i] >= 15 && temperatures[i] <= 25) {
                System.out.println("Mild day");
            } else {
                System.out.println("Cold day");
            }
        }
        System.out.println("\nTotal Hot Days: " + hotDays);
        //FOURTH QUESTION//
        int[] scores = {45, 67, 89, 50, 30};
        int passCount = 0;
        for (int i = 0; i < scores.length; i++) {
            System.out.println("Score: " + scores[i]);
            if (scores[i] >= 50) {
                System.out.println("Pass");
                passCount++;
            } else {
                System.out.println("Fail");
            }
        }
        System.out.println("\nTotal Passes: " + passCount);
        //FIFTH QUESTION//
        double[] prices = {25.50, 30.00, 15.75, 40.25, 10.00};
        double tot = 0;
        for (int i = 0; i < prices.length; i++) {
            System.out.println("Price: $" + prices[i]);
        }
        for (int i = 0; i < prices.length; i++) {
            tot += prices[i];
        }
        if (tot > 100) {
            tot = tot * 0.9;
            System.out.println("\n10% discount applied!");
        }

        System.out.println("Final Total: $" + tot);
    }
}
