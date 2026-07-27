package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.location.zzj;
import defpackage.jb3;
import defpackage.rl2;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzm extends AbstractSafeParcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private zzj f10641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ClientIdentity> f10642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private String f10643c;

    @VisibleForTesting
    static final List<ClientIdentity> d = Collections.emptyList();
    static final zzj e = new zzj();
    public static final Parcelable.Creator<zzm> CREATOR = new k();

    zzm(zzj zzjVar, List<ClientIdentity> list, String str) {
        this.f10641a = zzjVar;
        this.f10642b = list;
        this.f10643c = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzm)) {
            return false;
        }
        zzm zzmVar = (zzm) obj;
        return rl2.a(this.f10641a, zzmVar.f10641a) && rl2.a(this.f10642b, zzmVar.f10642b) && rl2.a(this.f10643c, zzmVar.f10643c);
    }

    public final int hashCode() {
        return this.f10641a.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.o(parcel, 1, this.f10641a, i, false);
        jb3.u(parcel, 2, this.f10642b, false);
        jb3.q(parcel, 3, this.f10643c, false);
        jb3.b(parcel, iA);
    }
}
