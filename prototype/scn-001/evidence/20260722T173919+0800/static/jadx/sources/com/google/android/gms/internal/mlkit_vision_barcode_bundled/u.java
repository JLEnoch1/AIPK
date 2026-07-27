package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.u;
import defpackage.gx5;
import defpackage.p26;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class u<MessageType extends u<MessageType, BuilderType>, BuilderType extends gx5<MessageType, BuilderType>> implements p26 {
    protected int zza = 0;

    @Override // defpackage.p26
    public final zzdf f() {
        try {
            int iA = a();
            zzdf zzdfVar = zzdf.zzb;
            byte[] bArr = new byte[iA];
            f0 f0Var = new f0(bArr, 0, iA);
            b(f0Var);
            f0Var.c();
            return new zzde(bArr);
        } catch (IOException e) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a ByteString threw an IOException (should never happen).", e);
        }
    }

    int h(a2 a2Var) {
        throw null;
    }

    public final byte[] i() {
        try {
            int iA = a();
            byte[] bArr = new byte[iA];
            f0 f0Var = new f0(bArr, 0, iA);
            b(f0Var);
            f0Var.c();
            return bArr;
        } catch (IOException e) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e);
        }
    }
}
