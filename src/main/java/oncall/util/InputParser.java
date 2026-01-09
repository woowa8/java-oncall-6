package oncall.util;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class InputParser {
    public List<String> parse(String input) {
        String[] split = input.split(",");
        String[] yoils = {"월","화","수","목","금","토","일"};

        if(!split[0].matches("[0-9]+")){
            throw new IllegalArgumentException("[ERROR] 월은 숫자여야 합니다.");
        }

        int month = Integer.parseInt(split[0]);
        if(month < 1 || month > 12){
            throw new IllegalArgumentException("[ERROR] 월은 1월과 12월 사이어야 합니다.");
        }

        for (String yoil : yoils) {
            if(yoil.equals(split[1])){
                return Arrays.asList(split);
            }
        }    // 어떤 요일과도 같은 값이 아닌 경우
        throw new IllegalArgumentException("[ERROR] 유효하지 않은 입력 값입니다. 다시 입력해 주세요.");
    }

    public List<String> parseUser(String input) {
        String[] split = input.split(",");

        Set<String> set = new HashSet<>(Arrays.asList(split));
        if(set.size() != split.length){
            throw new IllegalArgumentException("[ERROR] 중복된 닉네임이 있습니다.");
        }

        if(split.length < 5 || split.length > 35){
            throw new IllegalArgumentException("[ERROR] 근무자는 5명 이상, 35명 이하여야 합니다.");
        }

        return Arrays.asList(split);
    }
}
