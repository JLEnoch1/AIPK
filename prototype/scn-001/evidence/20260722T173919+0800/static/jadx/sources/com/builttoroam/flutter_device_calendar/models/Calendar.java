package com.builttoroam.flutter_device_calendar.models;

import defpackage.pn1;

/* JADX INFO: loaded from: classes2.dex */
public final class Calendar {
    private final String accountName;
    private final String accountType;
    private final int color;
    private final String id;
    private boolean isDefault;
    private boolean isReadOnly;
    private final String name;

    public Calendar(String str, String str2, int i, String str3, String str4) {
        pn1.f(str, "id");
        pn1.f(str2, "name");
        pn1.f(str3, "accountName");
        pn1.f(str4, "accountType");
        this.id = str;
        this.name = str2;
        this.color = i;
        this.accountName = str3;
        this.accountType = str4;
    }

    public final String getAccountName() {
        return this.accountName;
    }

    public final String getAccountType() {
        return this.accountType;
    }

    public final int getColor() {
        return this.color;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean isDefault() {
        return this.isDefault;
    }

    public final boolean isReadOnly() {
        return this.isReadOnly;
    }

    public final void setDefault(boolean z) {
        this.isDefault = z;
    }

    public final void setReadOnly(boolean z) {
        this.isReadOnly = z;
    }
}
