package com.google.android.gms.common;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.ml2;
import defpackage.wf1;

/* JADX INFO: loaded from: classes3.dex */
public final class zzo extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzo> CREATOR = new s();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f10598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f10599c;
    private final Context d;
    private final boolean e;
    private final boolean f;

    zzo(String str, boolean z, boolean z2, IBinder iBinder, boolean z3, boolean z4) {
        this.f10597a = str;
        this.f10598b = z;
        this.f10599c = z2;
        this.d = (Context) ml2.c(wf1.a.b(iBinder));
        this.e = z3;
        this.f = z4;
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [android.os.IBinder, wf1] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.f10597a;
        int iA = jb3.a(parcel);
        jb3.q(parcel, 1, str, false);
        jb3.c(parcel, 2, this.f10598b);
        jb3.c(parcel, 3, this.f10599c);
        jb3.i(parcel, 4, ml2.e(this.d), false);
        jb3.c(parcel, 5, this.e);
        jb3.c(parcel, 6, this.f);
        jb3.b(parcel, iA);
    }
}
