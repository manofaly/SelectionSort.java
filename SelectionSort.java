import java.util.ArrayList;
import java.util.Comparator;

public class SelectionSort {
    
    // Method to sort the ArrayList using selection sort 
    public static void sort(ArrayList<Student> list, Comparator<Student> comparator) {
        int n = list.size();
        
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            
            // Compare each element to the next
            for (int j = i + 1; j < n; j++) {
                if (comparator.compare(list.get(j), list.get(minIndex)) < 0) {
                    minIndex = j;
                }
            }
            
            // Swap the found minimum element with the first element
            if (minIndex != i) {
                Student temp = list.get(i);
                list.set(i, list.get(minIndex));
                list.set(minIndex, temp);
            }
        }
    }
}