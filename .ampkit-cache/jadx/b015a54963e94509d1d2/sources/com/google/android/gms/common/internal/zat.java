package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;

/* JADX INFO: loaded from: classes3.dex */
public final class zat extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zat> CREATOR = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f10523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Account f10524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10525c;

    @Nullable
    private final GoogleSignInAccount d;

    zat(int i, Account account, int i2, @Nullable GoogleSignInAccount googleSignInAccount) {
        this.f10523a = i;
        this.f10524b = account;
        this.f10525c = i2;
        this.d = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.f10523a;
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, i2);
        jb3.o(parcel, 2, this.f10524b, i, false);
        jb3.j(parcel, 3, this.f10525c);
        jb3.o(parcel, 4, this.d, i, false);
        jb3.b(parcel, iA);
    }

    public zat(Account account, int i, @Nullable GoogleSignInAccount googleSignInAccount) {
        this(2, account, i, googleSignInAccount);
    }
}
