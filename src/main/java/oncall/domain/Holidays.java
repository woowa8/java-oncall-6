package oncall.domain;

public enum Holidays {
    신정("신정", 1, 1),
    삼일절("삼일절", 3, 1),
    어린이날("어린이날", 5, 5),
    현충일("현충일", 6, 6),
    광복절("광복절", 8, 15),
    개천절("개천절", 10, 3),
    한글날("한글날", 10, 9),
    성탄절("성탄절", 12, 25);

    private String holidayName;
    private int month;
    private int day;

    Holidays(String holidayName, int month, int day) {
        this.holidayName = holidayName;
        this.month = month;
        this.day = day;
    }

    public String getHolidayName() {
        return holidayName;
    }

    public int getMonth() {
        return month;
    }

    public int getDay() {
        return day;
    }

    public static boolean isHoliday(int month, int day) {
        for (Holidays h : Holidays.values()) {
            if (h.getMonth() == month && h.getDay() == day) {
                return true;
            }
        }
        return false;
    }

}
