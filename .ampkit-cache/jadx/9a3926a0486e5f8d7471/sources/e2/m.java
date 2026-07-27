package e2;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.exoplayer2.o;
import com.google.android.exoplayer2.o1;
import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.t0;
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.util.q;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class m extends o implements Handler.Callback {
    private k A;
    private int B;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Handler f9678o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final l f9679p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final i f9680q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final t0 f9681r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f9682s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f9683t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f9684u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f9685v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private s0 f9686w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private g f9687x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private j f9688y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private k f9689z;

    public m(l lVar, Looper looper) {
        this(lVar, looper, i.f9674a);
    }

    private void P() {
        X(Collections.emptyList());
    }

    private long Q() {
        if (this.B == -1) {
            return Long.MAX_VALUE;
        }
        com.google.android.exoplayer2.util.a.e(this.f9689z);
        if (this.B >= this.f9689z.d()) {
            return Long.MAX_VALUE;
        }
        return this.f9689z.b(this.B);
    }

    private void R(h hVar) {
        String strValueOf = String.valueOf(this.f9686w);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 39);
        sb.append("Subtitle decoding failed. streamFormat=");
        sb.append(strValueOf);
        n.d("TextRenderer", sb.toString(), hVar);
        P();
        W();
    }

    private void S() {
        this.f9684u = true;
        this.f9687x = this.f9680q.b((s0) com.google.android.exoplayer2.util.a.e(this.f9686w));
    }

    private void T(List list) {
        this.f9679p.n(list);
    }

    private void U() {
        this.f9688y = null;
        this.B = -1;
        k kVar = this.f9689z;
        if (kVar != null) {
            kVar.release();
            this.f9689z = null;
        }
        k kVar2 = this.A;
        if (kVar2 != null) {
            kVar2.release();
            this.A = null;
        }
    }

    private void V() {
        U();
        ((g) com.google.android.exoplayer2.util.a.e(this.f9687x)).a();
        this.f9687x = null;
        this.f9685v = 0;
    }

    private void W() {
        V();
        S();
    }

    private void X(List list) {
        Handler handler = this.f9678o;
        if (handler != null) {
            handler.obtainMessage(0, list).sendToTarget();
        } else {
            T(list);
        }
    }

    @Override // com.google.android.exoplayer2.o
    protected void G() {
        this.f9686w = null;
        P();
        V();
    }

    @Override // com.google.android.exoplayer2.o
    protected void I(long j6, boolean z5) {
        P();
        this.f9682s = false;
        this.f9683t = false;
        if (this.f9685v != 0) {
            W();
        } else {
            U();
            ((g) com.google.android.exoplayer2.util.a.e(this.f9687x)).flush();
        }
    }

    @Override // com.google.android.exoplayer2.o
    protected void M(s0[] s0VarArr, long j6, long j7) {
        this.f9686w = s0VarArr[0];
        if (this.f9687x != null) {
            this.f9685v = 1;
        } else {
            S();
        }
    }

    @Override // com.google.android.exoplayer2.p1
    public int a(s0 s0Var) {
        if (this.f9680q.a(s0Var)) {
            return o1.a(s0Var.G == null ? 4 : 2);
        }
        return o1.a(q.p(s0Var.f4184n) ? 1 : 0);
    }

    @Override // com.google.android.exoplayer2.n1
    public boolean d() {
        return this.f9683t;
    }

    @Override // com.google.android.exoplayer2.n1, com.google.android.exoplayer2.p1
    public String f() {
        return "TextRenderer";
    }

    @Override // com.google.android.exoplayer2.n1
    public boolean g() {
        return true;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 0) {
            throw new IllegalStateException();
        }
        T((List) message.obj);
        return true;
    }

    @Override // com.google.android.exoplayer2.n1
    public void o(long j6, long j7) {
        boolean z5;
        if (this.f9683t) {
            return;
        }
        if (this.A == null) {
            ((g) com.google.android.exoplayer2.util.a.e(this.f9687x)).b(j6);
            try {
                this.A = (k) ((g) com.google.android.exoplayer2.util.a.e(this.f9687x)).d();
            } catch (h e6) {
                R(e6);
                return;
            }
        }
        if (getState() != 2) {
            return;
        }
        if (this.f9689z != null) {
            long jQ = Q();
            z5 = false;
            while (jQ <= j6) {
                this.B++;
                jQ = Q();
                z5 = true;
            }
        } else {
            z5 = false;
        }
        k kVar = this.A;
        if (kVar != null) {
            if (kVar.isEndOfStream()) {
                if (!z5 && Q() == Long.MAX_VALUE) {
                    if (this.f9685v == 2) {
                        W();
                    } else {
                        U();
                        this.f9683t = true;
                    }
                }
            } else if (kVar.timeUs <= j6) {
                k kVar2 = this.f9689z;
                if (kVar2 != null) {
                    kVar2.release();
                }
                this.B = kVar.a(j6);
                this.f9689z = kVar;
                this.A = null;
                z5 = true;
            }
        }
        if (z5) {
            com.google.android.exoplayer2.util.a.e(this.f9689z);
            X(this.f9689z.c(j6));
        }
        if (this.f9685v == 2) {
            return;
        }
        while (!this.f9682s) {
            try {
                j jVar = this.f9688y;
                if (jVar == null) {
                    jVar = (j) ((g) com.google.android.exoplayer2.util.a.e(this.f9687x)).e();
                    if (jVar == null) {
                        return;
                    } else {
                        this.f9688y = jVar;
                    }
                }
                if (this.f9685v == 1) {
                    jVar.setFlags(4);
                    ((g) com.google.android.exoplayer2.util.a.e(this.f9687x)).c(jVar);
                    this.f9688y = null;
                    this.f9685v = 2;
                    return;
                }
                int iN = N(this.f9681r, jVar, false);
                if (iN == -4) {
                    if (jVar.isEndOfStream()) {
                        this.f9682s = true;
                        this.f9684u = false;
                    } else {
                        s0 s0Var = this.f9681r.f4569b;
                        if (s0Var == null) {
                            return;
                        }
                        jVar.f9675h = s0Var.f4188r;
                        jVar.g();
                        this.f9684u &= !jVar.isKeyFrame();
                    }
                    if (!this.f9684u) {
                        ((g) com.google.android.exoplayer2.util.a.e(this.f9687x)).c(jVar);
                        this.f9688y = null;
                    }
                } else if (iN == -3) {
                    return;
                }
            } catch (h e7) {
                R(e7);
                return;
            }
        }
    }

    public m(l lVar, Looper looper, i iVar) {
        super(3);
        this.f9679p = (l) com.google.android.exoplayer2.util.a.e(lVar);
        this.f9678o = looper == null ? null : com.google.android.exoplayer2.util.s0.w(looper, this);
        this.f9680q = iVar;
        this.f9681r = new t0();
    }
}
