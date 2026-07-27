package com.google.android.exoplayer2.source;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.h2;
import com.google.android.exoplayer2.z0;
import defpackage.k52;
import defpackage.km0;
import defpackage.qx2;
import defpackage.u5;
import defpackage.xz3;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public interface o {

    public interface a {
        o a(z0 z0Var);

        a b(km0 km0Var);

        a c(com.google.android.exoplayer2.upstream.c cVar);
    }

    public static final class b extends k52 {
        public b(Object obj) {
            super(obj);
        }

        public b c(Object obj) {
            return new b(super.a(obj));
        }

        public b(Object obj, long j) {
            super(obj, j);
        }

        public b(Object obj, long j, int i) {
            super(obj, j, i);
        }

        public b(Object obj, int i, int i2, long j) {
            super(obj, i, i2, j);
        }

        public b(k52 k52Var) {
            super(k52Var);
        }
    }

    public interface c {
        void a(o oVar, h2 h2Var);
    }

    void a(c cVar);

    void c(Handler handler, p pVar);

    void d(p pVar);

    n e(b bVar, u5 u5Var, long j);

    void f(n nVar);

    void g(c cVar);

    z0 getMediaItem();

    void h(c cVar);

    void l(Handler handler, com.google.android.exoplayer2.drm.h hVar);

    void m(com.google.android.exoplayer2.drm.h hVar);

    void n() throws IOException;

    boolean p();

    @Nullable
    h2 q();

    void r(c cVar, @Nullable xz3 xz3Var, qx2 qx2Var);
}
