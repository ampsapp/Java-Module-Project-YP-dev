public class Race {
    private String leaderName = "";
    private int maxDistance = 0;
    private static final int RACE_DURATION_HOURS = 24;
    public void updateLeader (String carName, int carSpeed){
        int currentDistance = RACE_DURATION_HOURS * carSpeed;

        if (currentDistance > maxDistance) {
            maxDistance = currentDistance;
            leaderName = carName;
        }
    }

    //
    public String getLeaderName() {
        return leaderName;
    }
}
