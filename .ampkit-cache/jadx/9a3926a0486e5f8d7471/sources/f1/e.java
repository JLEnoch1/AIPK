package f1;

import c1.a0;
import com.google.android.exoplayer2.f1;
import com.google.android.exoplayer2.util.y;

/* JADX INFO: loaded from: classes.dex */
abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final a0 f9995a;

    public static final class a extends f1 {
        public a(String str) {
            super(str);
        }
    }

    protected e(a0 a0Var) {
        this.f9995a = a0Var;
    }

    public final boolean a(y yVar, long j6) {
        return b(yVar) && c(yVar, j6);
    }

    protected abstract boolean b(y yVar);

    protected abstract boolean c(y yVar, long j6);
}
