public class InventoryAnalyzer {

    static void analyzeInventory(int[] sectionA, int[] sectionB) {

        int sumA = 0, sumB = 0;
        int max = Integer.MIN_VALUE;
        String location = "";
        int index = -1;

        for (int i = 0; i < sectionA.length; i++) {
            sumA += sectionA[i];

            if (sectionA[i] > max) {
                max = sectionA[i];
                location = "Section A";
                index = i;
            }
        }

        for (int i = 0; i < sectionB.length; i++) {
            sumB += sectionB[i];

            if (sectionB[i] > max) {
                max = sectionB[i];
                location = "Section B";
                index = i;
            }
        }

        System.out.println("Section A Total: " + sumA);
        System.out.println("Section B Total: " + sumB);

        if (sumA == sumB)
            System.out.println("Status: Balanced");
        else
            System.out.println("Status: Not Balanced");

        System.out.println("Highest Quantity: " + max +
                " (" + location + ", Item " + (index + 1) + ")");
    }

    public static void main(String[] args) {

        int[] A = { 20, 15, 30 };
        int[] B = { 25, 10, 30 };

        analyzeInventory(A, B);

    }
}
