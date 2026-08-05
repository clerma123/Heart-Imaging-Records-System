package Logic;

import java.io.IOException;
import java.util.Random;

public class CTScanTechnician extends User {
    private int[] CACScores;

    public CTScanTechnician(String userID, String password, Role role) {
        super(userID, password, role);
        CACScores = new int[6];
    }

    public void performCTScan() {
        System.out.println("Performing CT Scan...");
        int LM = randomCACScore();
        int LAD = randomCACScore();
        int LCX = randomCACScore();
        int RCA = randomCACScore();
        int PDA = randomCACScore();
        int totalCAC = LM + LAD + LCX + RCA + PDA;

        CACScores[0] = LM;
        CACScores[1] = LAD;
        CACScores[2] = LCX;
        CACScores[3] = RCA;
        CACScores[4] = PDA;
        CACScores[5] = totalCAC;
    }

    public int[] recordCACScore() {
        return CACScores;
    }

    public void saveCTScanResults(CTTest results) throws IOException {
        results.storeCTScanData();
    }

    private int randomCACScore() {
        Random random = new Random();
        double roll = random.nextDouble();

        //60% chance of 0
        if (roll < 0.60) {
            return 0;
        }
        //25% chance of 1-25
        else if (roll < 0.85) {
            return random.nextInt(25) + 1;
        }
        //12% chance of 26-100
        else if (roll < 0.97) {
            return random.nextInt(100) + 26;
        }
        //3% chance of 126-300
        else {
            return random.nextInt(300) + 101;
        }
    }
}
