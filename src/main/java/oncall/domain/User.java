package oncall.domain;

public class User {
    private final String name;

    public User(String name) {
        validate(name);
        this.name = name;
    }

    private void validate(String name) {
        if (name.length() > 5) {
            throw new IllegalArgumentException("[ERROR] 닉네임은 5자를 넘을 수 없습니다.");
        }
    }

    public String getName() {
        return name;
    }
}
