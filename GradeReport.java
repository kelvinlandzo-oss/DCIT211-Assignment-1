public class GradeReport {

    public void executeGradeReport(double score) {
        if (!validateScore(score)) {
            System.out.println("Invalid Score");
            return;
        }
        char letterGrade = calculateLetterGrade(score);
        displayPerformanceMessage(letterGrade);
    }

    public double calculateClassAverage(double score1, double score2) {
        return (score1 + score2) / 2;
    }

    public double calculateClassAverage(double score1, double score2, double score3) {
        return (score1 + score2 + score3) / 3;
    }

    public double calculateClassAverage(double[] scores) {
        double sum = 0;
        for (double score : scores) {
            sum += score;
        }
        return sum / scores.length;
    }

    private boolean validateScore(double score) {
        return true;
    }

    private char calculateLetterGrade(double score) {
        return 'A';
    }

    private void displayPerformanceMessage(char grade) {
    }
}
