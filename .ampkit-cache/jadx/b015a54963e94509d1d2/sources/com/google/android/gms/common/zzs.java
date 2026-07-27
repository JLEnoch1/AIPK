package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.cy6;
import defpackage.jb3;
import defpackage.ml2;
import defpackage.wf1;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzs extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzs> CREATOR = new u();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final m f10604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f10605c;
    private final boolean d;

    zzs(String str, @Nullable IBinder iBinder, boolean z, boolean z2) {
        this.f10603a = str;
        n nVar = null;
        if (iBinder != null) {
            try {
                wf1 wf1VarD = cy6.b(iBinder).D();
                byte[] bArr = wf1VarD == null ? null : (byte[]) ml2.c(wf1VarD);
                if (bArr != null) {
                    nVar = new n(bArr);
                } else {
                    Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
                }
            } catch (RemoteException e) {
                Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e);
            }
        }
        this.f10604b = nVar;
        this.f10605c = z;
        this.d = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.f10603a;
        int iA = jb3.a(parcel);
        jb3.q(parcel, 1, str, false);
        m mVar = this.f10604b;
        if (mVar == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            mVar = null;
        }
        jb3.i(parcel, 2, mVar, false);
        jb3.c(parcel, 3, this.f10605c);
        jb3.c(parcel, 4, this.d);
        jb3.b(parcel, iA);
    }
}
