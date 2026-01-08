package oncall.dto;

import oncall.domain.User;

import java.util.List;

public record WorkingDto(
        List<User> weekUser,
        List<User> holidayUser
) {
}
