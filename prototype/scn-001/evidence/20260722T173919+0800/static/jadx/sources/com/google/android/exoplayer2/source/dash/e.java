package com.google.android.exoplayer2.source.dash;

import android.os.Handler;
import android.os.Message;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.source.a0;
import com.google.android.exoplayer2.v0;
import defpackage.bz3;
import defpackage.cq2;
import defpackage.cz3;
import defpackage.e70;
import defpackage.fa2;
import defpackage.p54;
import defpackage.qw;
import defpackage.t70;
import defpackage.u5;
import defpackage.vp0;
import defpackage.w11;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u5 f9744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f9745b;
    private e70 f;
    private long g;
    private boolean h;
    private boolean i;
    private boolean j;
    private final TreeMap<Long, Long> e = new TreeMap<>();
    private final Handler d = p54.x(this);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final vp0 f9746c = new vp0();

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f9747a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f9748b;

        public a(long j, long j2) {
            this.f9747a = j;
            this.f9748b = j2;
        }
    }

    public interface b {
        void a(long j);

        void b();
    }

    public final class c implements cz3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a0 f9749a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final w11 f9750b = new w11();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final fa2 f9751c = new fa2();
        private long d = -9223372036854775807L;

        c(u5 u5Var) {
            this.f9749a = a0.l(u5Var);
        }

        @Nullable
        private fa2 g() {
            this.f9751c.g();
            if (this.f9749a.S(this.f9750b, this.f9751c, 0, false) != -4) {
                return null;
            }
            this.f9751c.r();
            return this.f9751c;
        }

        private void k(long j, long j2) {
            e.this.d.sendMessage(e.this.d.obtainMessage(1, new a(j, j2)));
        }

        private void l() {
            while (this.f9749a.K(false)) {
                fa2 fa2VarG = g();
                if (fa2VarG != null) {
                    long j = fa2VarG.e;
                    Metadata metadataA = e.this.f9746c.a(fa2VarG);
                    if (metadataA != null) {
                        EventMessage eventMessage = (EventMessage) metadataA.d(0);
                        if (e.h(eventMessage.f9567a, eventMessage.f9568b)) {
                            m(j, eventMessage);
                        }
                    }
                }
            }
            this.f9749a.s();
        }

        private void m(long j, EventMessage eventMessage) {
            long jF = e.f(eventMessage);
            if (jF == -9223372036854775807L) {
                return;
            }
            k(j, jF);
        }

        @Override // defpackage.cz3
        public /* synthetic */ void a(cq2 cq2Var, int i) {
            bz3.b(this, cq2Var, i);
        }

        @Override // defpackage.cz3
        public void b(long j, int i, int i2, int i3, @Nullable cz3.a aVar) {
            this.f9749a.b(j, i, i2, i3, aVar);
            l();
        }

        @Override // defpackage.cz3
        public void c(cq2 cq2Var, int i, int i2) {
            this.f9749a.a(cq2Var, i);
        }

        @Override // defpackage.cz3
        public void d(v0 v0Var) {
            this.f9749a.d(v0Var);
        }

        @Override // defpackage.cz3
        public /* synthetic */ int e(t70 t70Var, int i, boolean z) {
            return bz3.a(this, t70Var, i, z);
        }

        @Override // defpackage.cz3
        public int f(t70 t70Var, int i, boolean z, int i2) throws IOException {
            return this.f9749a.e(t70Var, i, z);
        }

        public boolean h(long j) {
            return e.this.j(j);
        }

        public void i(qw qwVar) {
            long j = this.d;
            if (j == -9223372036854775807L || qwVar.h > j) {
                this.d = qwVar.h;
            }
            e.this.m(qwVar);
        }

        public boolean j(qw qwVar) {
            long j = this.d;
            return e.this.n(j != -9223372036854775807L && j < qwVar.g);
        }

        public void n() {
            this.f9749a.T();
        }
    }

    public e(e70 e70Var, b bVar, u5 u5Var) {
        this.f = e70Var;
        this.f9745b = bVar;
        this.f9744a = u5Var;
    }

    @Nullable
    private Map.Entry<Long, Long> e(long j) {
        return this.e.ceilingEntry(Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long f(EventMessage eventMessage) {
        try {
            return p54.L0(p54.D(eventMessage.e));
        } catch (ParserException unused) {
            return -9223372036854775807L;
        }
    }

    private void g(long j, long j2) {
        Long l = this.e.get(Long.valueOf(j2));
        if (l == null) {
            this.e.put(Long.valueOf(j2), Long.valueOf(j));
        } else if (l.longValue() > j) {
            this.e.put(Long.valueOf(j2), Long.valueOf(j));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean h(String str, String str2) {
        return "urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2));
    }

    private void i() {
        if (this.h) {
            this.i = true;
            this.h = false;
            this.f9745b.b();
        }
    }

    private void l() {
        this.f9745b.a(this.g);
    }

    private void p() {
        Iterator<Map.Entry<Long, Long>> it = this.e.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getKey().longValue() < this.f.h) {
                it.remove();
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.j) {
            return true;
        }
        if (message.what != 1) {
            return false;
        }
        a aVar = (a) message.obj;
        g(aVar.f9747a, aVar.f9748b);
        return true;
    }

    boolean j(long j) {
        e70 e70Var = this.f;
        boolean z = false;
        if (!e70Var.d) {
            return false;
        }
        if (this.i) {
            return true;
        }
        Map.Entry<Long, Long> entryE = e(e70Var.h);
        if (entryE != null && entryE.getValue().longValue() < j) {
            this.g = entryE.getKey().longValue();
            l();
            z = true;
        }
        if (z) {
            i();
        }
        return z;
    }

    public c k() {
        return new c(this.f9744a);
    }

    void m(qw qwVar) {
        this.h = true;
    }

    boolean n(boolean z) {
        if (!this.f.d) {
            return false;
        }
        if (this.i) {
            return true;
        }
        if (!z) {
            return false;
        }
        i();
        return true;
    }

    public void o() {
        this.j = true;
        this.d.removeCallbacksAndMessages(null);
    }

    public void q(e70 e70Var) {
        this.i = false;
        this.g = -9223372036854775807L;
        this.f = e70Var;
        p();
    }
}
