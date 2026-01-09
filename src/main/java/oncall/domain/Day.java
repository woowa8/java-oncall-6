package oncall.domain;

public class Day {
    private final int month;
    private final int day;
    private final String yoil;
    private final boolean isHoliday;    // 휴일
    private final boolean isWeekend;    // 주말은 따로 표시

    public Day(int month, int day, String yoil, boolean isHoliday, boolean isWeekend) {
        this.month = month;
        this.day = day;
        this.yoil = yoil;
        this.isHoliday = isHoliday;
        this.isWeekend = isWeekend;
    }

    public int getMonth() {
        return month;
    }

    public int getDay() {
        return day;
    }

    public String getYoil() {
        return yoil;
    }

    public boolean isHoliday() {
        return isHoliday;
    }

    public boolean isWeekend() {
        return isWeekend;
    }
}
