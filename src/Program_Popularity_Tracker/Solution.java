package Program_Popularity_Tracker;

import java.util.*;

class Program {

    private int programId;
    private String programTitle;
    private int durationInHours;
    private int totalRegistrations;
    private List<Integer> monthlyRegistrations;

    // Constructor
    public Program(int programId, String programTitle,
                   int durationInHours, int totalRegistrations,
                   List<Integer> monthlyRegistrations) {

        this.programId = programId;
        this.programTitle = programTitle;
        this.durationInHours = durationInHours;
        this.totalRegistrations = totalRegistrations;
        this.monthlyRegistrations = monthlyRegistrations;
    }

    // Getters and Setters
    public int getProgramId() {
        return programId;
    }

    public void setProgramId(int programId) {
        this.programId = programId;
    }

    public String getProgramTitle() {
        return programTitle;
    }

    public void setProgramTitle(String programTitle) {
        this.programTitle = programTitle;
    }

    public int getDurationInHours() {
        return durationInHours;
    }

    public void setDurationInHours(int durationInHours) {
        this.durationInHours = durationInHours;
    }

    public int getTotalRegistrations() {
        return totalRegistrations;
    }

    public void setTotalRegistrations(int totalRegistrations) {
        this.totalRegistrations = totalRegistrations;
    }

    public List<Integer> getMonthlyRegistrations() {
        return monthlyRegistrations;
    }

    public void setMonthlyRegistrations(List<Integer> monthlyRegistrations) {
        this.monthlyRegistrations = monthlyRegistrations;
    }
}

public class Solution {

    //Find program by ID
    public Program findProgramById(Program[] programs, int programId) {

        for (Program p : programs) {

            if (p.getProgramId() == programId) {
                return p;
            }
        }

        return null;
    }

    //Calculate popularity index
    public double calculatePopularityIndex(Program program) {

        List<Integer> list = program.getMonthlyRegistrations();

        if (list.size() < 3) {
            return 0.0;
        }

        int oldest = list.get(list.size() - 3);

        int latest = list.get(list.size() - 1);

        double result = (double)(latest - oldest) / oldest;

        if (result < 0) {
            return 0.0;
        }

        return Math.round(result * 100.0) / 100.0;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Program[] programs = new Program[n];

        for (int i = 0; i < n; i++) {

            int id = sc.nextInt();

            String title = sc.next();

            int duration = sc.nextInt();

            int total = sc.nextInt();

            int m = sc.nextInt();

            List<Integer> monthly = new ArrayList<>();

            for (int j = 0; j < m; j++) {
                monthly.add(sc.nextInt());
            }

            programs[i] = new Program(
                    id, title, duration, total, monthly
            );
        }

        int searchId = sc.nextInt();

        Solution obj = new Solution();

        // Call Method 1
        Program result = obj.findProgramById(programs, searchId);

        if (result == null) {

            System.out.println("Program id not found.");

        } else {

            // Call Method 2
            double popularity = obj.calculatePopularityIndex(result);

            System.out.println("Program Id: " + result.getProgramId());
            System.out.println("Program Title: " + result.getProgramTitle());
            System.out.println("Duration (Hours): " + result.getDurationInHours());
            System.out.println("Total Registrations: " + result.getTotalRegistrations());
            System.out.println("Monthly Registrations: " + result.getMonthlyRegistrations());
            System.out.println("Popularity Index: " + popularity);
        }

        sc.close();
    }
}

