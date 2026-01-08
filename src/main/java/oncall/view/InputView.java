package oncall.view;

import camp.nextstep.edu.missionutils.Console;
import oncall.domain.User;
import oncall.dto.StartDto;
import oncall.dto.WorkingDto;
import oncall.util.InputParser;

import java.util.List;
import java.util.function.Supplier;

public class InputView {
    private final InputParser inputParser;

    public InputView(InputParser inputParser) {
        this.inputParser = inputParser;
    }

    // 비상 근무를 배정할 월과 시작 요일을 입력하세요
    public StartDto inputMonthAndYoil() {
        return retryOnError(() -> {
            System.out.print("비상 근무를 배정할 월과 시작 요일을 입력하세요> ");
            String input = Console.readLine();
            List<String> parsed = inputParser.parse(input);

            StartDto dto = new StartDto(Integer.parseInt(parsed.get(0)), parsed.get(1));

            return dto;
        });
    }

    // 평일 비상 근무 순번대로 사원 닉네임을 입력하세요
    public WorkingDto inputPerson() {
        return retryOnError(() -> {
            List<User> user1 = inputUsersWeek();
            List<User> user2 = inputUsersHoliday(user1);

            return new WorkingDto(user1, user2);
        });
    }

    private List<User> inputUsersWeek() {
        System.out.print("평일 비상 근무 순번대로 사원 닉네임을 입력하세요> ");
        String week = Console.readLine();
        List<String> parsed = inputParser.parseUser(week);

        return parsed.stream().map(User::new).toList();
    }

    // TODO : 이렇게 이미 있는 객체를 재사용 해야 할때 STREAM 쓰는법 알아두기
    private List<User> inputUsersHoliday(List<User> users) {
        System.out.print("휴일 비상 근무 순번대로 사원 닉네임을 입력하세요> ");
        String week = Console.readLine();
        List<String> parsed = inputParser.parseUser(week);

        return parsed.stream().map(name -> findUserName(users, name)).toList();
    }

    private User findUserName(List<User> users, String name) {
        return users.stream()
                .filter(user -> user.getName().equals(name))
                .findFirst().orElseThrow(()  -> new IllegalArgumentException("[ERROR] 존재하지 않는 사원입니다: " + name));
    }

    private <T> T retryOnError(Supplier<T> supplier) {
        while (true) {
            try {
                return supplier.get();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
