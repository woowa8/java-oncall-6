package oncall.repository;

import oncall.domain.Month;

import java.util.ArrayList;
import java.util.List;

public class MonthRepository {
    private final List<Month> months;

    public MonthRepository() {
        months = new ArrayList<Month>();
    }

    public List<Month> getMonths() {
        return List.copyOf(months);
    }

    public Month findMonthByInt(int month) {
        return months.stream().filter(m -> m.getMonth() == month)
                .findFirst().orElse(null);
    }

    public void addMonth(Month month) {
        months.add(month);
    }
}
