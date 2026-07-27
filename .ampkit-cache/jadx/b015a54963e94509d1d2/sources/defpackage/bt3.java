package defpackage;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.a;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class bt3 implements x70 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x70 f2258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v70 f2259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2260c;
    private long d;

    public bt3(x70 x70Var, v70 v70Var) {
        this.f2258a = (x70) mf.e(x70Var);
        this.f2259b = (v70) mf.e(v70Var);
    }

    @Override // defpackage.x70
    public long a(a aVar) throws IOException {
        long jA = this.f2258a.a(aVar);
        this.d = jA;
        if (jA == 0) {
            return 0L;
        }
        if (aVar.h == -1 && jA != -1) {
            aVar = aVar.f(0L, jA);
        }
        this.f2260c = true;
        this.f2259b.a(aVar);
        return this.d;
    }

    @Override // defpackage.x70
    public void close() throws IOException {
        try {
            this.f2258a.close();
        } finally {
            if (this.f2260c) {
                this.f2260c = false;
                this.f2259b.close();
            }
        }
    }

    @Override // defpackage.x70
    public Map<String, List<String>> d() {
        return this.f2258a.d();
    }

    @Override // defpackage.x70
    public void g(xz3 xz3Var) {
        mf.e(xz3Var);
        this.f2258a.g(xz3Var);
    }

    @Override // defpackage.x70
    @Nullable
    public Uri getUri() {
        return this.f2258a.getUri();
    }

    @Override // defpackage.t70
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.d == 0) {
            return -1;
        }
        int i3 = this.f2258a.read(bArr, i, i2);
        if (i3 > 0) {
            this.f2259b.write(bArr, i, i3);
            long j = this.d;
            if (j != -1) {
                this.d = j - ((long) i3);
            }
        }
        return i3;
    }
}
