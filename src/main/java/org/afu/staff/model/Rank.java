package org.afu.staff.model;

public enum Rank {
    PRIVATE("Рядовий", RankGroup.SOLDIER),
    CORPORAL("Капрал", RankGroup.SOLDIER),
    SERGEANT("Сержант", RankGroup.SERGEANT),
    STAFF_SERGEANT("Старший сержант", RankGroup.SERGEANT),
    LIEUTENANT("Лейтенант", RankGroup.OFFICER),
    CAPTAIN("Капітан", RankGroup.OFFICER),
    MAJOR("Майор", RankGroup.OFFICER);

    private final String displayName;
    private final RankGroup group;

    Rank(String displayName, RankGroup group) {
        this.displayName = displayName;
        this.group = group;
    }

    public String getDisplayName() {
        return displayName;
    }

    public RankGroup getGroup() {
        return group;
    }
}
