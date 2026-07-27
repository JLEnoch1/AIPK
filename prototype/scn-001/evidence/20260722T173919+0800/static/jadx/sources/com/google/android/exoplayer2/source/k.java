package com.google.android.exoplayer2.source;

import android.net.Uri;
import androidx.annotation.Nullable;
import defpackage.cq2;
import defpackage.mf;
import defpackage.x70;
import defpackage.xz3;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class k implements x70 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x70 f9839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f9841c;
    private final byte[] d;
    private int e;

    public interface a {
        void b(cq2 cq2Var);
    }

    public k(x70 x70Var, int i, a aVar) {
        mf.a(i > 0);
        this.f9839a = x70Var;
        this.f9840b = i;
        this.f9841c = aVar;
        this.d = new byte[1];
        this.e = i;
    }

    private boolean h() throws IOException {
        if (this.f9839a.read(this.d, 0, 1) == -1) {
            return false;
        }
        int i = (this.d[0] & 255) << 4;
        if (i == 0) {
            return true;
        }
        byte[] bArr = new byte[i];
        int i2 = i;
        int i3 = 0;
        while (i2 > 0) {
            int i4 = this.f9839a.read(bArr, i3, i2);
            if (i4 == -1) {
                return false;
            }
            i3 += i4;
            i2 -= i4;
        }
        while (i > 0 && bArr[i - 1] == 0) {
            i--;
        }
        if (i > 0) {
            this.f9841c.b(new cq2(bArr, i));
        }
        return true;
    }

    @Override // defpackage.x70
    public long a(com.google.android.exoplayer2.upstream.a aVar) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.x70
    public void close() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.x70
    public Map<String, List<String>> d() {
        return this.f9839a.d();
    }

    @Override // defpackage.x70
    public void g(xz3 xz3Var) {
        mf.e(xz3Var);
        this.f9839a.g(xz3Var);
    }

    @Override // defpackage.x70
    @Nullable
    public Uri getUri() {
        return this.f9839a.getUri();
    }

    @Override // defpackage.t70
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.e == 0) {
            if (!h()) {
                return -1;
            }
            this.e = this.f9840b;
        }
        int i3 = this.f9839a.read(bArr, i, Math.min(this.e, i2));
        if (i3 != -1) {
            this.e -= i3;
        }
        return i3;
    }
}
