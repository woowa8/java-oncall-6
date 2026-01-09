package oncall.util;

import oncall.domain.Month;
import oncall.repository.MonthRepository;

public class InitData {
    private final MonthRepository monthRepository;

    public InitData(MonthRepository monthRepository) {
        this.monthRepository = monthRepository;
        init();
    }

    // 각 month를 미리 생성해야 한다. (maxday 때문에)
    public void init() {
        Month jan = new Month(1, 31);
        Month fed = new Month(2, 28);
        Month mar = new Month(3, 31);
        Month apr = new Month(4, 30);
        Month may = new Month(5, 31);
        Month jun = new Month(6, 30);
        Month jul = new Month(7, 31);
        Month aug = new Month(8, 31);
        Month sep = new Month(9, 30);
        Month oct = new Month(10, 31);
        Month nov = new Month(11, 30);
        Month dis = new Month(12, 31);

        monthRepository.addMonth(jan);
        monthRepository.addMonth(fed);
        monthRepository.addMonth(mar);
        monthRepository.addMonth(apr);
        monthRepository.addMonth(may);
        monthRepository.addMonth(jun);
        monthRepository.addMonth(jul);
        monthRepository.addMonth(aug);
        monthRepository.addMonth(sep);
        monthRepository.addMonth(oct);
        monthRepository.addMonth(nov);
        monthRepository.addMonth(dis);
    }
}
