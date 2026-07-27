package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.location.zzbh;
import defpackage.jb3;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class GeofencingRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GeofencingRequest> CREATOR = new l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<zzbh> f10963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f10965c;

    GeofencingRequest(List<zzbh> list, int i, String str) {
        this.f10963a = list;
        this.f10964b = i;
        this.f10965c = str;
    }

    public int q() {
        return this.f10964b;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("GeofencingRequest[");
        sb.append("geofences=");
        sb.append(this.f10963a);
        int i = this.f10964b;
        StringBuilder sb2 = new StringBuilder(30);
        sb2.append(", initialTrigger=");
        sb2.append(i);
        sb2.append(", ");
        sb.append(sb2.toString());
        String strValueOf = String.valueOf(this.f10965c);
        sb.append(strValueOf.length() != 0 ? "tag=".concat(strValueOf) : new String("tag="));
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.u(parcel, 1, this.f10963a, false);
        jb3.j(parcel, 2, q());
        jb3.q(parcel, 3, this.f10965c, false);
        jb3.b(parcel, iA);
    }
}
