package defpackage;

import java.io.IOException;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class jf2 implements og1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final jf2 f23055a = new jf2();

    private jf2() {
    }

    public static jf2 h() {
        return f23055a;
    }

    @Override // defpackage.og1
    public /* synthetic */ void Q(if3 if3Var) throws IOException {
        ng1.b(this, if3Var);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }

    @Override // defpackage.og1
    public /* synthetic */ boolean k() {
        return ng1.a(this);
    }

    @Override // defpackage.og1
    public void l(boolean z) throws IOException {
    }

    @Override // defpackage.og1
    public c43 n() {
        return null;
    }

    @Override // defpackage.og1
    public void o(long j) {
    }

    @Override // defpackage.og1
    public void z(if3 if3Var, jd1 jd1Var) throws IOException {
    }
}
