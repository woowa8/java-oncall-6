package oncall.service;

import oncall.domain.Day;
import oncall.domain.Holidays;
import oncall.domain.Month;
import oncall.domain.User;
import oncall.dto.ResultDto;
import oncall.dto.StartDto;
import oncall.dto.WorkingDto;
import oncall.repository.MonthRepository;

import java.util.*;

public class OnCallService {
    private final MonthRepository monthRepository;
    private final List<String> yoils;

    public OnCallService(MonthRepository monthRepository) {
        this.monthRepository = monthRepository;
        yoils = initYoil();
    }

    private List<String> initYoil() {
        List<String> yoils = new ArrayList<>();

        yoils.add("월");
        yoils.add("화");
        yoils.add("수");
        yoils.add("목");
        yoils.add("금");
        yoils.add("토");
        yoils.add("일");

        return yoils;
    }

    // 1. DAY 객체 생성 <null 위험 없음>
    public Month createDay(StartDto dto) {
        Month month = monthRepository.findMonthByInt(dto.month());
        int startInd = yoils.indexOf(dto.yoil());

        for (int i = 1; i <= month.getMaxDay(); i++) {
            String yoil = yoils.get((startInd + i - 1) % 7);
            boolean isHoliday = Holidays.isHoliday(dto.month(), i);

            boolean isWeekend = false;
            if ("토".equals(yoil) || "일".equals(yoil)) {
                isWeekend = true;
            }

            Day day = new Day(dto.month(), i, yoil, isHoliday, isWeekend);

            month.addDay(day);
        }
        return month;
    }

    // 2. 인원 배정하기
    public List<User> assignUser(WorkingDto dto, Month month) {
        List<User> users = new ArrayList<>();

        int weekInd = 0;
        int holidayInd = 0;

        List<Day> days = month.getDays();
        for (Day day : days) {
            if (day.isHoliday() || day.isWeekend()) {    // 타겟 요일이 휴일 혹은 주말인 경우
                User targetUser = chooseUser(users, holidayInd, dto.holidayUser());
                users.add(targetUser);
                holidayInd++;
                continue;
            }

            if (!day.isHoliday() && !day.isWeekend()) {    // 타겟 요일이 평일인 경우
                User targetUser = chooseUser(users, weekInd, dto.weekUser());
                users.add(targetUser);
                weekInd++;
            }
        }

        return users;
    }

    private User chooseUser(List<User> users, int ind, List<User> targetUsers) {
        User preUser = popUser(users);    // 없을 경우 null 가능성 있음

        ind = ind % targetUsers.size();
        User afterUser = popUser(targetUsers, ind);    // 더할 user

        if (preUser != null && (preUser.getName().equals(afterUser.getName()))) {
            // holiday list에서 현재 인덱스와 그 뒤의 것을 swap, 나가지 않도록 % 처리해주는거 잊지 말고
            swap(targetUsers, ind, ind + 1);
        }
        return popUser(targetUsers, ind);
    }

    private User popUser(List<User> users, int num) {
        if (users.isEmpty()) {
            return null;
        }
        return users.get(num);
    }

    // 현재 올라와 있는 것 중에 맨 마지막 것 출력
    private User popUser(List<User> users) {
        if (users.isEmpty()) {
            return null;
        }
        return users.get(users.size() - 1);
    }

    // 3. SWAP : TODO : 이거 혹시나 에러나면 그냥 []로 해서 구현하기
    public void swap(List<User> users, int pre, int after) {
        User[] userArray = new User[users.size()];
        for (int i = 0; i < users.size(); i++) {
            userArray[i] = users.get(i);
        }

        User a = userArray[pre];
        userArray[pre] = userArray[after];
        userArray[after] = a;

        users = Arrays.asList(userArray);
    }

    // 4. 내보낼 MAP 객체 만들기 TODO : (안에 maxDay 만큼만 있다고 보장되어 있어야 한다.)
    public List<ResultDto> assembleDto(List<User> users, Month month) {
        List<ResultDto> resultDtos = new ArrayList<>();

        for (int i = 0; i < month.getMaxDay(); i++) {
            ResultDto dto = new ResultDto(month.getDays().get(i), users.get(i));
            resultDtos.add(dto);
        }

        return resultDtos;
    }
}
