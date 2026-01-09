package oncall.dto;

import oncall.domain.Day;
import oncall.domain.User;

public record ResultDto(Day day, User user) {
}
