public class TestGradeReport {
    public static void main(String[] args) {
        GradeReport report = new GradeReport();
        
        System.out.println("--- Testing calculateClassAverage ---");
        System.out.println("Average of 85, 90: " + report.calculateClassAverage(85, 90));
        System.out.println("Average of 80, 85, 90: " + report.calculateClassAverage(80, 85, 90));
        
        double[] scores = {88, 92, 76, 95};
        System.out.println("Average of array [88, 92, 76, 95]: " + report.calculateClassAverage(scores));
        
        System.out.println("\n--- Testing executeGradeReport ---");
        report.executeGradeReport(85);
    }
}
