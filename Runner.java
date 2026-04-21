/**
 * The Runner class provides a simple entry point for demonstrating the system.
 * It loads sample data and prints timetable and report output.
 *
 * @author Sai Veerendra Patibandla
 */
public class Runner {
    public static void main(String[] args) {
        LeisureCentre leisureCentre = new LeisureCentre();
        leisureCentre.loadSampleData();

        System.out.println(leisureCentre.viewTimetableByDay(DayOfWeekSlot.SATURDAY));
        System.out.println(leisureCentre.viewTimetableByExercise("Yoga"));

        ReportGenerator reportGenerator = new ReportGenerator(leisureCentre);
        System.out.println(reportGenerator.generateLessonReport());
        System.out.println(reportGenerator.generateHighestIncomeExerciseReport());
    }
}
