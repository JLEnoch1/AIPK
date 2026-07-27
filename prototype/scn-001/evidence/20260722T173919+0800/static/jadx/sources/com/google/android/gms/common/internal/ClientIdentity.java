package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.fm5;
import defpackage.jb3;
import defpackage.rl2;

/* JADX INFO: loaded from: classes3.dex */
public class ClientIdentity extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ClientIdentity> CREATOR = new fm5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f10480b;

    public ClientIdentity(int i, @Nullable String str) {
        this.f10479a = i;
        this.f10480b = str;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ClientIdentity)) {
            return false;
        }
        ClientIdentity clientIdentity = (ClientIdentity) obj;
        return clientIdentity.f10479a == this.f10479a && rl2.a(clientIdentity.f10480b, this.f10480b);
    }

    public final int hashCode() {
        return this.f10479a;
    }

    @NonNull
    public final String toString() {
        return this.f10479a + Constants.COLON_SEPARATOR + this.f10480b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i) {
        int i2 = this.f10479a;
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, i2);
        jb3.q(parcel, 2, this.f10480b, false);
        jb3.b(parcel, iA);
    }
}
