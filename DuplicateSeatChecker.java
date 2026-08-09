public class DuplicateSeatChecker {
        static void checkDuplicateSeats(int[] seat) {
        boolean found = false;
        for (int i = 0; i < seat.length; i++) {
            for (int j = i + 1; j < seat.length; j++) {
                if (seat[i] == seat[j]) {
                    System.out.println("Duplicate Seat found : " + seat[i]);
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.print("No duplicate seats found");
        }
    }

    public static void main(String[] args) {
        int seats[] = { 101, 102, 103, 102, 105 };
        checkDuplicateSeats(seats);
    }

}   
