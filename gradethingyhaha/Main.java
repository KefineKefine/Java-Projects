class Main {

    public static double average(double[] list) {
        double result = 0.0;

        for (double i : list) {
            result += i;
        }

        result /= list.length;

        return result;
    }

    public static double average_int(int[] list) {
        double result = 0.0;

        for (int i : list) {
            result += i;
        }

        result /= list.length;

        return result;
    }
    public static void main(String[] args) {

        int[][] grades = {
            { 85, 78, 92, 88 }, // math
            { 75, 82, 88, 90 }, // science
            { 90, 85, 88, 92 }, // english
            { 88, 92, 85, 80 }, // history
        };

        String[] grade_labels = {
            "Math",
            "Science",
            "English",
            "History",
        };

        double[] averages = new double[4];

        System.out.println("Overall grades for each subject: ");

        for (int subject_idx = 0; subject_idx < grades.length; subject_idx++) {
            double k = average_int(grades[subject_idx]);
            averages[subject_idx] = k;
            System.out.println(grade_labels[subject_idx] + ": " + Double.toString(k));
        }

        System.out.println("Average grade across all subjects: " + Double.toString(average(averages)));

    }
}
