package tj.abad.duobtms.database.model;

public enum CargoStatus {
    FORMALIZED("formalized", "Груз оформлен"),
    ONROAD("onroad", "Груз в пути"),
    ARRIVED("arrived", "Груз прибыл в конечном складе"),
    ISSUED("issued", "Груз выдано клиентом"),
    RETURNED("return", "Возврат груза");
    private String value;
    private String description;

    CargoStatus(String value, String description) {
        this.value = value;
        this.description = description;
    }

    public String getValue() {
        return value;
    }

    public String getDescription() {
        return description;
    }

}
