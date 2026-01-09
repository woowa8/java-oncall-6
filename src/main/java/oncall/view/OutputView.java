package oncall.view;

import oncall.dto.ResultDto;

import java.util.List;

public class OutputView {

    public void printOnCall(List<ResultDto> resultDtos) {
        System.out.println();
        for (ResultDto resultDto : resultDtos) {
            int month = resultDto.day().getMonth();
            int day = resultDto.day().getDay();

            boolean isHoliday = resultDto.day().isHoliday();

            String yoil = resultDto.day().getYoil();
            String user = resultDto.user().getName();

            if (isHoliday) {
                System.out.println(month + "월 " + day + "일 " + yoil + "(휴일) " + user);
                continue;
            }
            System.out.println(month + "월 " + day + "일 " + yoil + " " + user);
        }
        System.out.println();
    }
}
