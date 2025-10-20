package entity;
//Maria Abergel 345210470 Rema Naamneh 318695681 

public enum SweetnessLevel {
    DRY("Dry"),
    SWEET("Sweet"),
    SEMI_DRY("Semi-Dry"),
    SEMI_SWEET("Semi-Sweet");

    private final String label;

    SweetnessLevel(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    public static SweetnessLevel fromString(String label) {
        for (SweetnessLevel level : SweetnessLevel.values()) {
            if (level.label.equalsIgnoreCase(label)) {
                return level;
            }
        }
        throw new IllegalArgumentException("Invalid Sweetness Level: " + label);
    }
}
