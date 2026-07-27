package com.builttoroam.flutter_device_calendar.models;

import defpackage.pn1;

/* JADX INFO: loaded from: classes2.dex */
public final class Attendee {
    private final Integer attendanceStatus;
    private final String emailAddress;
    private final Boolean isOrganizer;
    private final String name;
    private final int role;

    public Attendee(String str, String str2, int i, Integer num, Boolean bool) {
        pn1.f(str, "emailAddress");
        this.emailAddress = str;
        this.name = str2;
        this.role = i;
        this.attendanceStatus = num;
        this.isOrganizer = bool;
    }

    public final Integer getAttendanceStatus() {
        return this.attendanceStatus;
    }

    public final String getEmailAddress() {
        return this.emailAddress;
    }

    public final String getName() {
        return this.name;
    }

    public final int getRole() {
        return this.role;
    }

    public final Boolean isOrganizer() {
        return this.isOrganizer;
    }
}
