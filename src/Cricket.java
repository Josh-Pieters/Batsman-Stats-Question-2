public abstract class Cricket implements ICricket
{
    String batsmanName;
    String stadiumName;
    int runsScored;

    public Cricket(String batsmanName, String stadiumName, int runsScored)
    {
        this.batsmanName = batsmanName;
        this.stadiumName = stadiumName;
        this.runsScored = runsScored;
    }

    @Override
    public String getBatsman() {
        return batsmanName;
    }

    @Override
    public String getStadium() {
        return stadiumName;
    }

    @Override
    public int getRunsScored() {
        return runsScored;
    }
}
