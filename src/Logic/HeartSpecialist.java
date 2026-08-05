package Logic;

public class HeartSpecialist extends User{
    private CTTest currentReport;

    public HeartSpecialist(String userID, String password, Role role) {
        super(userID, password, role);
    }

    public void reviewCTScanResults(String patientID) {
        System.out.println("Reviewing CT scan results...");
        currentReport = CTTest.getCACScores(patientID);

    }

    public String determineRisk() {
        System.out.println("Determining risk...");
        int totalCACScore = Integer.parseInt(currentReport.getTotaCACScore());
        if (totalCACScore == 0) {
            return "No plaque. Your risk of heart attack is low.";
        }
        else if (totalCACScore <= 10) {
            return "Small amount of plaque. You have less than a 10 percent chance of having heart disease, and your risk of heart attack is low.";
        }
        else if (totalCACScore <= 100) {
            return "Some plaque. You have mild heart disease and a moderate chance of heart attack. Your doctor may recommend other treatment in addition to lifestyle changes.";
        }
        else if (totalCACScore <= 400) {
            return "Moderate amount of plaque. You have heart disease and plaque may be blocking an artery. Your chance of having a heart attack is moderate to high. Your health professional may want more tests and may start treatment.";
        }
        else {
            return "Large amount of plaque. You have more than a 90 percent chance that plaque is blocking one of your arteries. Your chance of heart attack is high. Your health professional will want more tests and will start treatment.";
        }
    }

    public void communicateResultsToPatient() {
        System.out.println("Sending an email to the patient...");
    }
}
