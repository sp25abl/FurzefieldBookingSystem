import java.util.ArrayList;

/**
 * The ReportGenerator class creates the required coursework reports.
 * It reports lesson attendance, ratings and highest exercise income.
 *
 * @author Sai Veerendra Patibandla
 */
public class ReportGenerator {
    private LeisureCentre leisureCentre;

    public ReportGenerator(LeisureCentre leisureCentre) {
        this.leisureCentre = leisureCentre;
    }

    /**
     * Generate the lesson attendance and average rating report.
     * @return A formatted report string for all lessons.
     */
    public String generateLessonReport() {
        String report = "Lesson attendance and average rating report\n";
        ArrayList<Lesson> lessons = leisureCentre.getLessons();
        for (Lesson lesson : lessons) {
            report = report + lesson.getLessonId() + " - " + lesson.getDay() + " "
                    + lesson.getTimeSlot() + " - " + lesson.getExerciseType().getName()
                    + " | Members: " + lesson.getBookedCount()
                    + " | Average rating: " + String.format("%.2f", lesson.getAverageRating()) + "\n";
        }
        return report;
    }

    /**
     * Generate the report for the exercise type with the highest income.
     * @return A formatted report string for the highest income exercise.
     */
    public String generateHighestIncomeExerciseReport() {
        ArrayList<ExerciseType> exerciseTypes = leisureCentre.getExerciseTypes();
        ExerciseType bestExercise = null;
        double highestIncome = -1.0;

        for (ExerciseType exerciseType : exerciseTypes) {
            double income = leisureCentre.calculateIncomeForExercise(exerciseType.getName());
            if (income > highestIncome) {
                highestIncome = income;
                bestExercise = exerciseType;
            }
        }

        if (bestExercise == null) {
            return "No exercise income data available.";
        }

        return "Highest income exercise: " + bestExercise.getName() + " with total income £"
                + String.format("%.2f", highestIncome);
    }
}
