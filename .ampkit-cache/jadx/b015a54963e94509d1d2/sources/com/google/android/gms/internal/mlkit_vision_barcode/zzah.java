package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.ir5;
import defpackage.jb3;
import defpackage.rl2;

/* JADX INFO: loaded from: classes3.dex */
public final class zzah extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzah> CREATOR = new ir5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10696b;

    public zzah() {
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzah)) {
            return false;
        }
        zzah zzahVar = (zzah) obj;
        return this.f10695a == zzahVar.f10695a && rl2.a(Boolean.valueOf(this.f10696b), Boolean.valueOf(zzahVar.f10696b));
    }

    public final int hashCode() {
        return rl2.b(Integer.valueOf(this.f10695a), Boolean.valueOf(this.f10696b));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.j(parcel, 2, this.f10695a);
        jb3.c(parcel, 3, this.f10696b);
        jb3.b(parcel, iA);
    }

    public zzah(int i, boolean z) {
        this.f10695a = i;
        this.f10696b = z;
    }
}
