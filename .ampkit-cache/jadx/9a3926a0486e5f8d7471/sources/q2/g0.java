package q2;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class g0 implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f12994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f12995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Uri f12996c = Uri.EMPTY;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map f12997d = Collections.emptyMap();

    public g0(l lVar) {
        this.f12994a = (l) com.google.android.exoplayer2.util.a.e(lVar);
    }

    @Override // q2.l
    public long b(o oVar) {
        this.f12996c = oVar.f13022a;
        this.f12997d = Collections.emptyMap();
        long jB = this.f12994a.b(oVar);
        this.f12996c = (Uri) com.google.android.exoplayer2.util.a.e(k());
        this.f12997d = f();
        return jB;
    }

    @Override // q2.l
    public void close() {
        this.f12994a.close();
    }

    @Override // q2.l
    public Map f() {
        return this.f12994a.f();
    }

    @Override // q2.l
    public void i(i0 i0Var) {
        com.google.android.exoplayer2.util.a.e(i0Var);
        this.f12994a.i(i0Var);
    }

    @Override // q2.l
    public Uri k() {
        return this.f12994a.k();
    }

    public long q() {
        return this.f12995b;
    }

    public Uri r() {
        return this.f12996c;
    }

    @Override // q2.h
    public int read(byte[] bArr, int i6, int i7) {
        int i8 = this.f12994a.read(bArr, i6, i7);
        if (i8 != -1) {
            this.f12995b += (long) i8;
        }
        return i8;
    }

    public Map s() {
        return this.f12997d;
    }

    public void t() {
        this.f12995b = 0L;
    }
}
