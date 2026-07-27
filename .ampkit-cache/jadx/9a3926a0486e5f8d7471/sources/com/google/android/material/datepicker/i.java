package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: loaded from: classes.dex */
final class i implements Comparable, Parcelable {
    public static final Parcelable.Creator<i> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Calendar f5321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f5322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f5323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f5324d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f5325e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final long f5326f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f5327g;

    static class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public i createFromParcel(Parcel parcel) {
            return i.f(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public i[] newArray(int i6) {
            return new i[i6];
        }
    }

    private i(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarD = s.d(calendar);
        this.f5321a = calendarD;
        this.f5322b = calendarD.get(2);
        this.f5323c = calendarD.get(1);
        this.f5324d = calendarD.getMaximum(7);
        this.f5325e = calendarD.getActualMaximum(5);
        this.f5326f = calendarD.getTimeInMillis();
    }

    static i f(int i6, int i7) {
        Calendar calendarK = s.k();
        calendarK.set(1, i6);
        calendarK.set(2, i7);
        return new i(calendarK);
    }

    static i g(long j6) {
        Calendar calendarK = s.k();
        calendarK.setTimeInMillis(j6);
        return new i(calendarK);
    }

    static i h() {
        return new i(s.i());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public int compareTo(i iVar) {
        return this.f5321a.compareTo(iVar.f5321a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f5322b == iVar.f5322b && this.f5323c == iVar.f5323c;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f5322b), Integer.valueOf(this.f5323c)});
    }

    int i() {
        int firstDayOfWeek = this.f5321a.get(7) - this.f5321a.getFirstDayOfWeek();
        return firstDayOfWeek < 0 ? firstDayOfWeek + this.f5324d : firstDayOfWeek;
    }

    long j(int i6) {
        Calendar calendarD = s.d(this.f5321a);
        calendarD.set(5, i6);
        return calendarD.getTimeInMillis();
    }

    int k(long j6) {
        Calendar calendarD = s.d(this.f5321a);
        calendarD.setTimeInMillis(j6);
        return calendarD.get(5);
    }

    String l(Context context) {
        if (this.f5327g == null) {
            this.f5327g = f.c(context, this.f5321a.getTimeInMillis());
        }
        return this.f5327g;
    }

    long m() {
        return this.f5321a.getTimeInMillis();
    }

    i n(int i6) {
        Calendar calendarD = s.d(this.f5321a);
        calendarD.add(2, i6);
        return new i(calendarD);
    }

    int o(i iVar) {
        if (this.f5321a instanceof GregorianCalendar) {
            return ((iVar.f5323c - this.f5323c) * 12) + (iVar.f5322b - this.f5322b);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f5323c);
        parcel.writeInt(this.f5322b);
    }
}
