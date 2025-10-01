package tj.abad.duobtms.database.model;

import java.util.Arrays;

public enum MoneyUnit {

    TJS("TJS", "Сомони"),
    RUB("RUB", "Рубль"),
    USD("USD", "Доллар"),
    CNY("CNY", "Юан");

    private final String displayName;
    private final String type;

    MoneyUnit(String type, String displayName) {
        this.displayName = displayName;
        this.type = type;
    }

    public static String getType(String type) {
        return Arrays.stream(values())
                .filter(e -> e.type.equals(type))
                .map(e -> e.type)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Incorrect value"));
    }

    public static MoneyUnit getUnit(String type) {
        return Arrays.stream(values())
                .filter(e -> e.type.equals(type))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Incorrect value"));
    }

    @Override
    public String toString() {
        return type;
    }
}
