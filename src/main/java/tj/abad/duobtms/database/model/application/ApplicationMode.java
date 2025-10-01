package tj.abad.duobtms.database.model.application;

import java.util.HashMap;
import java.util.Map;

public enum ApplicationMode {
    BALANCE_CLIENT("balance-client"),
    ARTICLE_INCOME("article-income"),
    ARTICLE_OUTCOME("article-outcome"),
    TRANSACTION_MONEY("transaction-money"),
    ROAD_DRIVER("road-driver");

    private static final Map<String, ApplicationMode> BY_PATH = new HashMap<>();

    static {
        for (var item : values()) {
            BY_PATH.put(item.path, item);
        }
    }

    private final String path;

    ApplicationMode(String path) {
        this.path = path;
    }

    public static ApplicationMode valueOfPath(String path) {
        return BY_PATH.get(path);
    }
}
