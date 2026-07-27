package com.google.android.gms.common;

import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.Nullable;
import defpackage.cq5;
import defpackage.cy6;
import defpackage.ml2;
import defpackage.mz2;
import defpackage.wf1;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
abstract class m extends cy6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10536a;

    protected m(byte[] bArr) {
        mz2.a(bArr.length == 25);
        this.f10536a = Arrays.hashCode(bArr);
    }

    protected static byte[] f(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    @Override // defpackage.cq5
    public final wf1 D() {
        return ml2.e(i());
    }

    @Override // defpackage.cq5
    public final int S() {
        return this.f10536a;
    }

    public final boolean equals(@Nullable Object obj) {
        wf1 wf1VarD;
        if (obj != null && (obj instanceof cq5)) {
            try {
                cq5 cq5Var = (cq5) obj;
                if (cq5Var.S() == this.f10536a && (wf1VarD = cq5Var.D()) != null) {
                    return Arrays.equals(i(), (byte[]) ml2.c(wf1VarD));
                }
                return false;
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f10536a;
    }

    abstract byte[] i();
}
