package defpackage;

import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.h;
import com.google.android.exoplayer2.source.o;
import com.google.android.exoplayer2.source.p;
import com.google.android.exoplayer2.v0;
import com.google.android.exoplayer2.y1;
import defpackage.xj;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface z5 extends y1.d, p, xj.a, h {
    void C(List<o.b> list, @Nullable o.b bVar);

    void D(b6 b6Var);

    void a(Exception exc);

    void b(String str);

    void c(String str, long j, long j2);

    void d(String str);

    void e(String str, long j, long j2);

    void f(v0 v0Var, @Nullable ea0 ea0Var);

    void g(long j);

    void h(Exception exc);

    void i(y90 y90Var);

    void j(y90 y90Var);

    void k(y90 y90Var);

    void l(int i, long j);

    void m(Object obj, long j);

    void n(v0 v0Var, @Nullable ea0 ea0Var);

    void o(Exception exc);

    void p(int i, long j, long j2);

    void q(y90 y90Var);

    void r(long j, int i);

    void release();

    void u();

    void v(y1 y1Var, Looper looper);
}
