package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;

/* JADX INFO: loaded from: classes3.dex */
public final class zax extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zax> CREATOR = new k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f10529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10531c;

    @Nullable
    @Deprecated
    private final Scope[] d;

    zax(int i, int i2, int i3, @Nullable Scope[] scopeArr) {
        this.f10529a = i;
        this.f10530b = i2;
        this.f10531c = i3;
        this.d = scopeArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.f10529a;
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, i2);
        jb3.j(parcel, 2, this.f10530b);
        jb3.j(parcel, 3, this.f10531c);
        jb3.t(parcel, 4, this.d, i, false);
        jb3.b(parcel, iA);
    }
}
