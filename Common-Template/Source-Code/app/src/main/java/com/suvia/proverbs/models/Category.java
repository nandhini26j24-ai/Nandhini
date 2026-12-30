package com.suvia.proverbs.models;

public class Category {
    private final long id;
    private final String nameEn;
    private final String nameTa;
    private final String iconKey;

    public Category(long id, String nameEn, String nameTa, String iconKey) {
        this.id = id;
        this.nameEn = nameEn;
        this.nameTa = nameTa;
        this.iconKey = iconKey;
    }

    public long getId() {
        return id;
    }

    public String getNameEn() {
        return nameEn;
    }

    public String getNameTa() {
        return nameTa;
    }

    public String getIconKey() {
        return iconKey;
    }

    @Override
    public String toString() {
        return nameEn + " (" + nameTa + ")";
    }
}
