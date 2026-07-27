package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
class e implements Parcelable {
    public static final Parcelable.Creator<e> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f5671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f5672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f5673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f5674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f5675e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f5676f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f5677g;

    static class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e createFromParcel(Parcel parcel) {
            return new e(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public e[] newArray(int i6) {
            return new e[i6];
        }
    }

    public e() {
        this(0);
    }

    public static String e(Resources resources, CharSequence charSequence) {
        return f(resources, charSequence, "%02d");
    }

    public static String f(Resources resources, CharSequence charSequence, String str) {
        return String.format(resources.getConfiguration().locale, str, Integer.valueOf(Integer.parseInt(String.valueOf(charSequence))));
    }

    private static int j(int i6) {
        return i6 >= 12 ? 1 : 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f5674d == eVar.f5674d && this.f5675e == eVar.f5675e && this.f5673c == eVar.f5673c && this.f5676f == eVar.f5676f;
    }

    public int g() {
        if (this.f5673c == 1) {
            return this.f5674d % 24;
        }
        int i6 = this.f5674d;
        if (i6 % 12 == 0) {
            return 12;
        }
        return this.f5677g == 1 ? i6 - 12 : i6;
    }

    public c h() {
        return this.f5672b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f5673c), Integer.valueOf(this.f5674d), Integer.valueOf(this.f5675e), Integer.valueOf(this.f5676f)});
    }

    public c i() {
        return this.f5671a;
    }

    public void k(int i6) {
        if (this.f5673c == 1) {
            this.f5674d = i6;
        } else {
            this.f5674d = (i6 % 12) + (this.f5677g != 1 ? 0 : 12);
        }
    }

    public void l(int i6) {
        this.f5675e = i6 % 60;
    }

    public void m(int i6) {
        int i7;
        if (i6 != this.f5677g) {
            this.f5677g = i6;
            int i8 = this.f5674d;
            if (i8 < 12 && i6 == 1) {
                i7 = i8 + 12;
            } else if (i8 < 12 || i6 != 0) {
                return;
            } else {
                i7 = i8 - 12;
            }
            this.f5674d = i7;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f5674d);
        parcel.writeInt(this.f5675e);
        parcel.writeInt(this.f5676f);
        parcel.writeInt(this.f5673c);
    }

    public e(int i6) {
        this(0, 0, 10, i6);
    }

    public e(int i6, int i7, int i8, int i9) {
        this.f5674d = i6;
        this.f5675e = i7;
        this.f5676f = i8;
        this.f5673c = i9;
        this.f5677g = j(i6);
        this.f5671a = new c(59);
        this.f5672b = new c(i9 == 1 ? 24 : 12);
    }

    protected e(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
    }
}
