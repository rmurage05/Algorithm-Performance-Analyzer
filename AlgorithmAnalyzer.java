public class AlgorithmAnalyzer {
    
    // --- Modified to include repetitions for statistical average ---
    public static long measureSortingTime(int[] array, String algorithm, int repetitions) {
        long totalTime = 0;
        
        for (int r = 0; r < repetitions; r++) {
            // CLONE the array inside the loop to ensure the algorithm starts with an UN-sorted array 
            // for every repetition.
            int[] arrayForRep = array.clone(); 
            
            long startTime = System.nanoTime();
            switch (algorithm) {
                case "QuickSort":
                    QuickSort.sort(arrayForRep);
                    break;
                case "MergeSort":
                    MergeSort.sort(arrayForRep);
                    break;
                default:
                    throw new IllegalArgumentException("Invalid sorting algorithm: " + algorithm);
            }
            long endTime = System.nanoTime();
            totalTime += (endTime - startTime);
            
            // Optional: Check if the array was correctly sorted after the run
            if (!isSorted(arrayForRep)) {
                System.err.println("Warning: " + algorithm + " failed validation on run " + (r+1));
            }
        }
        
        return totalTime / repetitions; // Return the average time
    }

    // --- Searching and Graph methods remain largely the same in structure ---

    public static long measureSearchingTime(int[] array, int target, String algorithm) {
        long startTime = System.nanoTime();
        switch (algorithm) {
            case "BinarySearch":
                BinarySearch.search(array, target);
                break;
            default:
                throw new IllegalArgumentException("Invalid searching algorithm: " + algorithm);
        }
        long endTime = System.nanoTime();
        return endTime - startTime;
    }

    public static long measureGraphAlgorithmTime(int[][] graph, int start, String algorithm) {
        long startTime = System.nanoTime();
        switch (algorithm) {
            case "Dijkstra":
                Dijkstra.dijkstra(graph, start);
                break;
            default:
                throw new IllegalArgumentException("Invalid graph algorithm: " + algorithm);
        }
        long endTime = System.nanoTime();
        return endTime - startTime;
    }
    
    // --- NEW METHOD for Validation ---
    public static boolean isSorted(int[] array) {
        for (int i = 0; i < array.length - 1; i++) {
            if (array[i] > array[i + 1]) {
                return false;
            }
        }
        return true;
    }
}
