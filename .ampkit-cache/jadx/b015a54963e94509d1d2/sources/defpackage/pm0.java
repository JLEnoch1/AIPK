package defpackage;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.v0;
import defpackage.cz3;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class pm0 implements cz3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f25281a = new byte[4096];

    @Override // defpackage.cz3
    public /* synthetic */ void a(cq2 cq2Var, int i) {
        bz3.b(this, cq2Var, i);
    }

    @Override // defpackage.cz3
    public void b(long j, int i, int i2, int i3, @Nullable cz3.a aVar) {
    }

    @Override // defpackage.cz3
    public void c(cq2 cq2Var, int i, int i2) {
        cq2Var.T(i);
    }

    @Override // defpackage.cz3
    public void d(v0 v0Var) {
    }

    @Override // defpackage.cz3
    public /* synthetic */ int e(t70 t70Var, int i, boolean z) {
        return bz3.a(this, t70Var, i, z);
    }

    @Override // defpackage.cz3
    public int f(t70 t70Var, int i, boolean z, int i2) throws IOException {
        int i3 = t70Var.read(this.f25281a, 0, Math.min(this.f25281a.length, i));
        if (i3 != -1) {
            return i3;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }
}
