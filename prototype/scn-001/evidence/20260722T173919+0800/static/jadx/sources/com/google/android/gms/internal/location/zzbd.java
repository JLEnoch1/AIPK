package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.location.LocationRequest;
import defpackage.jb3;
import defpackage.rl2;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbd extends AbstractSafeParcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LocationRequest f10632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ClientIdentity> f10633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private String f10634c;
    private boolean d;
    private boolean e;
    private boolean f;

    @Nullable
    private String g;
    private boolean h = true;
    static final List<ClientIdentity> i = Collections.emptyList();
    public static final Parcelable.Creator<zzbd> CREATOR = new i();

    zzbd(LocationRequest locationRequest, List<ClientIdentity> list, @Nullable String str, boolean z, boolean z2, boolean z3, String str2) {
        this.f10632a = locationRequest;
        this.f10633b = list;
        this.f10634c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
        this.g = str2;
    }

    @Deprecated
    public static zzbd d(LocationRequest locationRequest) {
        return new zzbd(locationRequest, i, null, false, false, false, null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzbd)) {
            return false;
        }
        zzbd zzbdVar = (zzbd) obj;
        return rl2.a(this.f10632a, zzbdVar.f10632a) && rl2.a(this.f10633b, zzbdVar.f10633b) && rl2.a(this.f10634c, zzbdVar.f10634c) && this.d == zzbdVar.d && this.e == zzbdVar.e && this.f == zzbdVar.f && rl2.a(this.g, zzbdVar.g);
    }

    public final int hashCode() {
        return this.f10632a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f10632a);
        if (this.f10634c != null) {
            sb.append(" tag=");
            sb.append(this.f10634c);
        }
        if (this.g != null) {
            sb.append(" moduleId=");
            sb.append(this.g);
        }
        sb.append(" hideAppOps=");
        sb.append(this.d);
        sb.append(" clients=");
        sb.append(this.f10633b);
        sb.append(" forceCoarseLocation=");
        sb.append(this.e);
        if (this.f) {
            sb.append(" exemptFromBackgroundThrottle");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = jb3.a(parcel);
        jb3.o(parcel, 1, this.f10632a, i2, false);
        jb3.u(parcel, 5, this.f10633b, false);
        jb3.q(parcel, 6, this.f10634c, false);
        jb3.c(parcel, 7, this.d);
        jb3.c(parcel, 8, this.e);
        jb3.c(parcel, 9, this.f);
        jb3.q(parcel, 10, this.g, false);
        jb3.b(parcel, iA);
    }
}
