package oncall.domain;

import java.util.ArrayList;
import java.util.List;

public class Month {
    private final int month;
    private final int maxDay;
    private final List<Day> days;

    public Month(int month, int maxDay) {
        validateMonth(month);
        this.month = month;
        this.maxDay = maxDay;
        this.days = new ArrayList<>();
    }

    private void validateMonth(int month) {
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("[ERROR] 월은 1월과 12월 사이어야 합니다.");
        }
    }

    public int getMonth() {
        return month;
    }

    public int getMaxDay() {
        return maxDay;
    }

    public void addDay(Day day) {
        days.add(day);
    }

    public List<Day> getDays() {
        return List.copyOf(days);
    }
}
