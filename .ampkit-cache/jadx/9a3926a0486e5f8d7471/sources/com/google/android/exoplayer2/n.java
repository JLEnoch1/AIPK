package com.google.android.exoplayer2;

import com.google.android.exoplayer2.j1;
import com.google.android.exoplayer2.y1;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class n implements j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final y1.c f4050a = new y1.c();

    protected static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j1.a f4051a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f4052b;

        public a(j1.a aVar) {
            this.f4051a = aVar;
        }

        public void a(b bVar) {
            if (this.f4052b) {
                return;
            }
            bVar.a(this.f4051a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            return this.f4051a.equals(((a) obj).f4051a);
        }

        public int hashCode() {
            return this.f4051a.hashCode();
        }
    }

    protected interface b {
        void a(j1.a aVar);
    }

    public final long l() {
        y1 y1VarI = i();
        if (y1VarI.p()) {
            return -9223372036854775807L;
        }
        return y1VarI.m(j(), this.f4050a).c();
    }

    public final void m(long j6) {
        d(j(), j6);
    }

    public void n(w0 w0Var) {
        o(Collections.singletonList(w0Var));
    }

    public void o(List list) {
        g(list, true);
    }
}
