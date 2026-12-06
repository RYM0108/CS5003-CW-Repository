public class InsertionSort {
    //Implemented Insertion Sort Algorithm from scratch
    public static void insertion_sort(Activity[] activities) {
        int n = activities.length;

        for (int i = 1; i < n; i++) {
            Activity key = activities[i];
            int j = i - 1;

            while (j >= 0 && activities[j].getTransactionAmount() > key.getTransactionAmount()) {
                activities[j + 1] = activities[j];
                j = j - 1;
            }
            activities[j + 1] = key;
        }
    }
}