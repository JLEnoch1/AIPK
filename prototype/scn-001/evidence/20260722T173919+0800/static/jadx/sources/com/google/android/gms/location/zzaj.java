package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.rl2;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaj> CREATOR = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f10993c;
    private final long d;

    zzaj(int i, int i2, long j, long j2) {
        this.f10991a = i;
        this.f10992b = i2;
        this.f10993c = j;
        this.d = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzaj.class == obj.getClass()) {
            zzaj zzajVar = (zzaj) obj;
            if (this.f10991a == zzajVar.f10991a && this.f10992b == zzajVar.f10992b && this.f10993c == zzajVar.f10993c && this.d == zzajVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return rl2.b(Integer.valueOf(this.f10992b), Integer.valueOf(this.f10991a), Long.valueOf(this.d), Long.valueOf(this.f10993c));
    }

    public final String toString() {
        return "NetworkLocationStatus: Wifi status: " + this.f10991a + " Cell status: " + this.f10992b + " elapsed time NS: " + this.d + " system time ms: " + this.f10993c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, this.f10991a);
        jb3.j(parcel, 2, this.f10992b);
        jb3.l(parcel, 3, this.f10993c);
        jb3.l(parcel, 4, this.d);
        jb3.b(parcel, iA);
    }
}
