public class Race {
    public String leaderName = "";
    public int maxDistance = 0;

    public void updateLeader (String carName, int carSpeed){
        int currentDistance = 24 * carSpeed;

        if (currentDistance > maxDistance) {
            maxDistance = currentDistance;
            leaderName = carName;
        }
    }
}
