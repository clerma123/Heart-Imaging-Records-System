package Logic;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class CTTest {
    private String PatientID;
    private int totalCACScore;
    private int LMScore;
    private int LADScore;
    private int LCXScore;
    private int RCAScore;
    private int PDAScore;

    public CTTest(String PatientID, int totalCACScore, int LIVScore, int LADScore, int LCXScore, int RCAScore, int PDAScore) {
        this.PatientID = PatientID;
        this.totalCACScore = totalCACScore;
        this.LMScore = LIVScore;
        this.LADScore = LADScore;
        this.LCXScore = LCXScore;
        this.RCAScore = RCAScore;
        this.PDAScore = PDAScore;
    }

    public void storeCTScanData() throws IOException {
        Path recordFolder = Path.of("CT_Records");

        if (!Files.exists(recordFolder)) {
            Files.createDirectory(recordFolder);
        }

        Files.write(
                Path.of("CT_Records/" + PatientID + "_CTResults.txt"),
                List.of(PatientID, Integer.toString(totalCACScore), Integer.toString(LMScore), Integer.toString(LADScore), Integer.toString(LCXScore), Integer.toString(RCAScore), Integer.toString(PDAScore)
        ));
    }

    public static CTTest getCACScores(String patientID) {
        Path recordFile = Path.of("CT_Records/" + patientID + "_CTResults.txt");

        //Return null if there is no record with that patientID
        if (!Files.exists(recordFile)) {
            return null;
        }

        try {
            List<String> CTInfo = Files.readAllLines(recordFile);
            int totalCACScore = Integer.parseInt(CTInfo.get(1));
            int LMScore = Integer.parseInt(CTInfo.get(2));
            int LADScore = Integer.parseInt(CTInfo.get(3));
            int LCXScore = Integer.parseInt(CTInfo.get(4));
            int RCAScore = Integer.parseInt(CTInfo.get(5));
            int PDAScore = Integer.parseInt(CTInfo.get(6));

            return new CTTest(CTInfo.get(0), totalCACScore, LMScore, LADScore, LCXScore, RCAScore, PDAScore);

        } catch (IOException e) {
            e.printStackTrace();
            //Return null if there is an error reading the file
            return null;
        }
    }

    public String getTotaCACScore() {
        return Integer.toString(totalCACScore);
    }

    public String getLMScore() {
        return Integer.toString(LMScore);
    }

    public String getLADScore() {
        return Integer.toString(LADScore);
    }

    public String getLCXScore() {
        return Integer.toString(LCXScore);
    }

    public String getRCAScore() {
        return Integer.toString(RCAScore);
    }

    public String getPDAScore() {
        return Integer.toString(PDAScore);
    }
}
