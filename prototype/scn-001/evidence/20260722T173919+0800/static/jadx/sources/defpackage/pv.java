package defpackage;

import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import defpackage.ba0;
import defpackage.pv;
import java.util.ArrayDeque;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes3.dex */
abstract class pv implements vq3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayDeque<b> f25342a = new ArrayDeque<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayDeque<zq3> f25343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PriorityQueue<b> f25344c;

    @Nullable
    private b d;
    private long e;
    private long f;

    private static final class b extends yq3 implements Comparable<b> {
        private long j;

        private b() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            if (l() != bVar.l()) {
                return l() ? 1 : -1;
            }
            long j = this.e - bVar.e;
            if (j == 0) {
                j = this.j - bVar.j;
                if (j == 0) {
                    return 0;
                }
            }
            return j > 0 ? 1 : -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c extends zq3 {
        private ba0.a<c> f;

        public c(ba0.a<c> aVar) {
            this.f = aVar;
        }

        @Override // defpackage.ba0
        public final void p() {
            this.f.a(this);
        }
    }

    public pv() {
        for (int i = 0; i < 10; i++) {
            this.f25342a.add(new b());
        }
        this.f25343b = new ArrayDeque<>();
        for (int i2 = 0; i2 < 2; i2++) {
            this.f25343b.add(new c(new ba0.a() { // from class: ov
                @Override // ba0.a
                public final void a(ba0 ba0Var) {
                    this.f25046a.n((pv.c) ba0Var);
                }
            }));
        }
        this.f25344c = new PriorityQueue<>();
    }

    private void m(b bVar) {
        bVar.g();
        this.f25342a.add(bVar);
    }

    @Override // defpackage.vq3
    public void a(long j) {
        this.e = j;
    }

    protected abstract uq3 e();

    protected abstract void f(yq3 yq3Var);

    @Override // defpackage.x90
    public void flush() {
        this.f = 0L;
        this.e = 0L;
        while (!this.f25344c.isEmpty()) {
            m((b) p54.j(this.f25344c.poll()));
        }
        b bVar = this.d;
        if (bVar != null) {
            m(bVar);
            this.d = null;
        }
    }

    @Override // defpackage.x90
    @Nullable
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public yq3 d() throws SubtitleDecoderException {
        mf.g(this.d == null);
        if (this.f25342a.isEmpty()) {
            return null;
        }
        b bVarPollFirst = this.f25342a.pollFirst();
        this.d = bVarPollFirst;
        return bVarPollFirst;
    }

    @Override // defpackage.x90
    @Nullable
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public zq3 b() throws SubtitleDecoderException {
        if (this.f25343b.isEmpty()) {
            return null;
        }
        while (!this.f25344c.isEmpty() && ((b) p54.j(this.f25344c.peek())).e <= this.e) {
            b bVar = (b) p54.j(this.f25344c.poll());
            if (bVar.l()) {
                zq3 zq3Var = (zq3) p54.j(this.f25343b.pollFirst());
                zq3Var.f(4);
                m(bVar);
                return zq3Var;
            }
            f(bVar);
            if (k()) {
                uq3 uq3VarE = e();
                zq3 zq3Var2 = (zq3) p54.j(this.f25343b.pollFirst());
                zq3Var2.q(bVar.e, uq3VarE, LocationRequestCompat.PASSIVE_INTERVAL);
                m(bVar);
                return zq3Var2;
            }
            m(bVar);
        }
        return null;
    }

    @Nullable
    protected final zq3 i() {
        return this.f25343b.pollFirst();
    }

    protected final long j() {
        return this.e;
    }

    protected abstract boolean k();

    @Override // defpackage.x90
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void c(yq3 yq3Var) throws SubtitleDecoderException {
        mf.a(yq3Var == this.d);
        b bVar = (b) yq3Var;
        if (bVar.k()) {
            m(bVar);
        } else {
            long j = this.f;
            this.f = 1 + j;
            bVar.j = j;
            this.f25344c.add(bVar);
        }
        this.d = null;
    }

    protected void n(zq3 zq3Var) {
        zq3Var.g();
        this.f25343b.add(zq3Var);
    }

    @Override // defpackage.x90
    public void release() {
    }
}
