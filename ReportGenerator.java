import java.util.List;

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
        StringBuilder report = new StringBuilder("Lesson attendance and average rating report\n");
        List<Lesson> lessons = leisureCentre.getLessons();
        for (Lesson lesson : lessons) {
            report.append(lesson.getLessonId()).append(" - ").append(lesson.getDay()).append(" ")
                    .append(lesson.getTimeSlot()).append(" - ").append(lesson.getExerciseType().getName())
                    .append(" | Members: ").append(lesson.getBookedCount())
                    .append(" | Average rating: ")
                    .append(lesson.getReviews().isEmpty() ? "N/A" : String.format("%.2f", lesson.getAverageRating()))
                    .append("\n");
        }
        return report.toString();
    }

    /**
     * Generate the report for the exercise type with the highest income.
     * @return A formatted report string for the highest income exercise.
     */
    public String generateHighestIncomeExerciseReport() {
        List<ExerciseType> exerciseTypes = leisureCentre.getExerciseTypes();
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
