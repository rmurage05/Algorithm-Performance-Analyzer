import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javafx.application.Application;

public class Main {
    
    // Defines the input sizes (N) to test, demonstrating how runtime scales.
    private static final int[] INPUT_SIZES = {1000, 5000, 10000, 20000, 50000, 100000};
    // Repetitions for statistical reliability.
    private static final int REPETITIONS = 5; 

    public static void main(String[] args) {
        // Map to hold results: Key = Algorithm Name, Value = List of Data Points (N, Time)
        Map<String, List<PerformanceChart.DataPoint>> performanceData = new HashMap<>();
        
        // Initialize the lists for algorithms we are testing
        performanceData.put("QuickSort", new ArrayList<>());
        performanceData.put("MergeSort", new ArrayList<>());

        // --- 1. Run Benchmarks Across Multiple Input Sizes ---
        for (int size : INPUT_SIZES) {
            System.out.println("--- Testing N = " + size + " ---");
            
            // Generate a fresh random array for all tests at this size
            int[] originalArray = generateRandomArray(size); 

            // Test QuickSort
            // We use a clone inside measureSortingTime for each repetition, but we clone here
            // to ensure a fresh, unsorted array for the set of runs for this algorithm.
            int[] qsArray = originalArray.clone(); 
            long avgQSTime = AlgorithmAnalyzer.measureSortingTime(qsArray, "QuickSort", REPETITIONS);
            System.out.println("QuickSort (N=" + size + "): " + avgQSTime + " ns (Avg of " + REPETITIONS + " runs)");
            performanceData.get("QuickSort").add(new PerformanceChart.DataPoint(size, avgQSTime));

            // Test MergeSort
            int[] msArray = originalArray.clone(); 
            long avgMSTime = AlgorithmAnalyzer.measureSortingTime(msArray, "MergeSort", REPETITIONS);
            System.out.println("MergeSort (N=" + size + "): " + avgMSTime + " ns (Avg of " + REPETITIONS + " runs)");
            performanceData.get("MergeSort").add(new PerformanceChart.DataPoint(size, avgMSTime));
        }

        // --- 2. Launch Visualization (Passing Data) ---
        PerformanceChart.setPerformanceData(performanceData);
        Application.launch(PerformanceChart.class, args);
    }

    private static int[] generateRandomArray(int size) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = (int) (Math.random() * size * 2); 
        }
        return array;
    }
    
    // Example for a worst-case scenario (Reverse Sorted)
    private static int[] generateReverseSortedArray(int size) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = size - i;
        }
        return array;
    }
}