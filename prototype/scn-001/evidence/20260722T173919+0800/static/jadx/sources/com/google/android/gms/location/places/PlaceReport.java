package com.google.android.gms.location.places;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import defpackage.jb3;
import defpackage.rl2;

/* JADX INFO: loaded from: classes3.dex */
public class PlaceReport extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<PlaceReport> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f10987c;
    private final String d;

    PlaceReport(int i, String str, String str2, String str3) {
        this.f10985a = i;
        this.f10986b = str;
        this.f10987c = str2;
        this.d = str3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PlaceReport)) {
            return false;
        }
        PlaceReport placeReport = (PlaceReport) obj;
        return rl2.a(this.f10986b, placeReport.f10986b) && rl2.a(this.f10987c, placeReport.f10987c) && rl2.a(this.d, placeReport.d);
    }

    public int hashCode() {
        return rl2.b(this.f10986b, this.f10987c, this.d);
    }

    public String q() {
        return this.f10986b;
    }

    public String toString() {
        rl2.a aVarC = rl2.c(this);
        aVarC.a("placeId", this.f10986b);
        aVarC.a(RemoteMessageConst.Notification.TAG, this.f10987c);
        if (!"unknown".equals(this.d)) {
            aVarC.a("source", this.d);
        }
        return aVarC.toString();
    }

    public String w() {
        return this.f10987c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, this.f10985a);
        jb3.q(parcel, 2, q(), false);
        jb3.q(parcel, 3, w(), false);
        jb3.q(parcel, 4, this.d, false);
        jb3.b(parcel, iA);
    }
}
