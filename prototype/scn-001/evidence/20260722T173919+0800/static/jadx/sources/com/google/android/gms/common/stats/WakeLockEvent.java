package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.jb3;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class WakeLockEvent extends StatsEvent {

    @NonNull
    public static final Parcelable.Creator<WakeLockEvent> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f10594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f10595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10596c;
    private final String d;
    private final String e;
    private final String f;
    private final int g;

    @Nullable
    private final List h;
    private final String i;
    private final long j;
    private final int k;
    private final String l;
    private final float m;
    private final long n;
    private final boolean o;

    WakeLockEvent(int i, long j, int i2, String str, int i3, @Nullable List list, String str2, long j2, int i4, String str3, String str4, float f, long j3, String str5, boolean z) {
        this.f10594a = i;
        this.f10595b = j;
        this.f10596c = i2;
        this.d = str;
        this.e = str3;
        this.f = str5;
        this.g = i3;
        this.h = list;
        this.i = str2;
        this.j = j2;
        this.k = i4;
        this.l = str4;
        this.m = f;
        this.n = j3;
        this.o = z;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    @NonNull
    public final String A() {
        List list = this.h;
        String strJoin = list == null ? "" : TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, list);
        int i = this.k;
        String str = this.e;
        String str2 = this.l;
        float f = this.m;
        String str3 = this.f;
        int i2 = this.g;
        String str4 = this.d;
        boolean z = this.o;
        StringBuilder sb = new StringBuilder();
        sb.append("\t");
        sb.append(str4);
        sb.append("\t");
        sb.append(i2);
        sb.append("\t");
        sb.append(strJoin);
        sb.append("\t");
        sb.append(i);
        sb.append("\t");
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append("\t");
        if (str2 == null) {
            str2 = "";
        }
        sb.append(str2);
        sb.append("\t");
        sb.append(f);
        sb.append("\t");
        sb.append(str3 != null ? str3 : "");
        sb.append("\t");
        sb.append(z);
        return sb.toString();
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final int q() {
        return this.f10596c;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final long w() {
        return this.f10595b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, this.f10594a);
        jb3.l(parcel, 2, this.f10595b);
        jb3.q(parcel, 4, this.d, false);
        jb3.j(parcel, 5, this.g);
        jb3.s(parcel, 6, this.h, false);
        jb3.l(parcel, 8, this.j);
        jb3.q(parcel, 10, this.e, false);
        jb3.j(parcel, 11, this.f10596c);
        jb3.q(parcel, 12, this.i, false);
        jb3.q(parcel, 13, this.l, false);
        jb3.j(parcel, 14, this.k);
        jb3.g(parcel, 15, this.m);
        jb3.l(parcel, 16, this.n);
        jb3.q(parcel, 17, this.f, false);
        jb3.c(parcel, 18, this.o);
        jb3.b(parcel, iA);
    }
}
