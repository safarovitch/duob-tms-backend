package tj.abad.duobtms.database.model;

import java.util.Arrays;

public enum ArticleType {
    INCOME("income"), OUTCOME("outcome");
    private String name;

    ArticleType(String name) {
        this.name = name;
    }

    public static ArticleType getByName(String name) {
        return Arrays.stream(ArticleType.values())
                .filter(e->e.getName().equals(name))
                .findFirst().orElseThrow(()->new IllegalArgumentException("invalid article type"));
    }

    public String getName() {
        return name;
    }
}
