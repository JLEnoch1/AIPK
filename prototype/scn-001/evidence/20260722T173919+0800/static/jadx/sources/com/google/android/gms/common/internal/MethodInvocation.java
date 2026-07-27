package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.wo5;

/* JADX INFO: loaded from: classes3.dex */
public class MethodInvocation extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<MethodInvocation> CREATOR = new wo5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10491c;
    private final long d;
    private final long e;

    @Nullable
    private final String f;

    @Nullable
    private final String g;
    private final int h;
    private final int i;

    public MethodInvocation(int i, int i2, int i3, long j, long j2, @Nullable String str, @Nullable String str2, int i4, int i5) {
        this.f10489a = i;
        this.f10490b = i2;
        this.f10491c = i3;
        this.d = j;
        this.e = j2;
        this.f = str;
        this.g = str2;
        this.h = i4;
        this.i = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i) {
        int i2 = this.f10489a;
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, i2);
        jb3.j(parcel, 2, this.f10490b);
        jb3.j(parcel, 3, this.f10491c);
        jb3.l(parcel, 4, this.d);
        jb3.l(parcel, 5, this.e);
        jb3.q(parcel, 6, this.f, false);
        jb3.q(parcel, 7, this.g, false);
        jb3.j(parcel, 8, this.h);
        jb3.j(parcel, 9, this.i);
        jb3.b(parcel, iA);
    }
}
