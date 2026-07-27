package defpackage;

import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import java.io.Closeable;

/* JADX INFO: loaded from: classes3.dex */
@WorkerThread
public interface zp0 extends Closeable {
    boolean C(k04 k04Var);

    void D0(k04 k04Var, long j);

    void K(Iterable<rs2> iterable);

    int cleanUp();

    void e(Iterable<rs2> iterable);

    Iterable<rs2> f(k04 k04Var);

    long g0(k04 k04Var);

    Iterable<k04> t();

    @Nullable
    rs2 u0(k04 k04Var, pp0 pp0Var);
}
