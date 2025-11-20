import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.stage.Stage;

import java.util.List;
import java.util.Map;

public class PerformanceChart extends Application {
    
    // A class to hold a single data point (N, Time)
    public static class DataPoint {
        public final int inputSize;
        public final long executionTime;

        public DataPoint(int inputSize, long executionTime) {
            this.inputSize = inputSize;
            this.executionTime = executionTime;
        }
    }

    // Static variable to store the data passed from Main
    private static Map<String, List<DataPoint>> performanceData;

    // Static setter method for Main to pass the data
    public static void setPerformanceData(Map<String, List<DataPoint>> data) {
        performanceData = data;
    }

    @Override
    public void start(Stage stage) {
        stage.setTitle("Algorithm Performance Comparison");

        final NumberAxis xAxis = new NumberAxis();
        final NumberAxis yAxis = new NumberAxis();
        xAxis.setLabel("Input Size (N)");
        yAxis.setLabel("Average Execution Time (ns)");

        final LineChart<Number, Number> lineChart = new LineChart<>(xAxis, yAxis);
        lineChart.setTitle("Algorithm Scaling Analysis");

        // --- DYNAMICALLY ADD SERIES FROM THE PERFORMANCE DATA ---
        if (performanceData != null) {
            for (Map.Entry<String, List<DataPoint>> entry : performanceData.entrySet()) {
                String algorithmName = entry.getKey();
                List<DataPoint> dataPoints = entry.getValue();

                XYChart.Series<Number, Number> series = new XYChart.Series<>();
                series.setName(algorithmName);

                for (DataPoint point : dataPoints) {
                    series.getData().add(new XYChart.Data<>(point.inputSize, point.executionTime));
                }
                
                lineChart.getData().add(series);
            }
        }
        // --- END DYNAMIC DATA ---

        Scene scene = new Scene(lineChart, 800, 600);
        stage.setScene(scene);
        stage.show();
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}