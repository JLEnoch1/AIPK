package com.google.android.exoplayer2.drm;

import android.media.DeniedByServerException;
import android.media.MediaCryptoException;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.DrmInitData;
import defpackage.qx2;
import defpackage.s50;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public interface m {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f9405a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f9406b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f9407c;

        public a(byte[] bArr, String str, int i) {
            this.f9405a = bArr;
            this.f9406b = str;
            this.f9407c = i;
        }

        public byte[] a() {
            return this.f9405a;
        }

        public String b() {
            return this.f9406b;
        }
    }

    public interface b {
        void a(m mVar, @Nullable byte[] bArr, int i, int i2, @Nullable byte[] bArr2);
    }

    public interface c {
        m a(UUID uuid);
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f9408a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f9409b;

        public d(byte[] bArr, String str) {
            this.f9408a = bArr;
            this.f9409b = str;
        }

        public byte[] a() {
            return this.f9408a;
        }

        public String b() {
            return this.f9409b;
        }
    }

    Map<String, String> a(byte[] bArr);

    d b();

    byte[] c() throws MediaDrmException;

    void d(byte[] bArr, byte[] bArr2);

    void e(@Nullable b bVar);

    void f(byte[] bArr) throws DeniedByServerException;

    int g();

    void h(byte[] bArr, qx2 qx2Var);

    s50 i(byte[] bArr) throws MediaCryptoException;

    boolean j(byte[] bArr, String str);

    void k(byte[] bArr);

    @Nullable
    byte[] l(byte[] bArr, byte[] bArr2) throws DeniedByServerException, NotProvisionedException;

    a m(byte[] bArr, @Nullable List<DrmInitData.SchemeData> list, int i, @Nullable HashMap<String, String> map) throws NotProvisionedException;

    void release();
}
