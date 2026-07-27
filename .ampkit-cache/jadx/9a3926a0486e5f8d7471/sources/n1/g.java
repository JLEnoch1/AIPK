package n1;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.exoplayer2.o;
import com.google.android.exoplayer2.o1;
import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.t0;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class g extends o implements Handler.Callback {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final d f12398o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final f f12399p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Handler f12400q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final e f12401r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final a[] f12402s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final long[] f12403t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f12404u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f12405v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private c f12406w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f12407x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f12408y;

    public g(f fVar, Looper looper) {
        this(fVar, looper, d.f12396a);
    }

    private void P(a aVar, List list) {
        for (int i6 = 0; i6 < aVar.h(); i6++) {
            s0 s0VarB = aVar.g(i6).b();
            if (s0VarB == null || !this.f12398o.a(s0VarB)) {
                list.add(aVar.g(i6));
            } else {
                c cVarB = this.f12398o.b(s0VarB);
                byte[] bArr = (byte[]) com.google.android.exoplayer2.util.a.e(aVar.g(i6).d());
                this.f12401r.clear();
                this.f12401r.f(bArr.length);
                ((ByteBuffer) com.google.android.exoplayer2.util.s0.j(this.f12401r.f3728b)).put(bArr);
                this.f12401r.g();
                a aVarA = cVarB.a(this.f12401r);
                if (aVarA != null) {
                    P(aVarA, list);
                }
            }
        }
    }

    private void Q() {
        Arrays.fill(this.f12402s, (Object) null);
        this.f12404u = 0;
        this.f12405v = 0;
    }

    private void R(a aVar) {
        Handler handler = this.f12400q;
        if (handler != null) {
            handler.obtainMessage(0, aVar).sendToTarget();
        } else {
            S(aVar);
        }
    }

    private void S(a aVar) {
        this.f12399p.O(aVar);
    }

    @Override // com.google.android.exoplayer2.o
    protected void G() {
        Q();
        this.f12406w = null;
    }

    @Override // com.google.android.exoplayer2.o
    protected void I(long j6, boolean z5) {
        Q();
        this.f12407x = false;
    }

    @Override // com.google.android.exoplayer2.o
    protected void M(s0[] s0VarArr, long j6, long j7) {
        this.f12406w = this.f12398o.b(s0VarArr[0]);
    }

    @Override // com.google.android.exoplayer2.p1
    public int a(s0 s0Var) {
        if (this.f12398o.a(s0Var)) {
            return o1.a(s0Var.G == null ? 4 : 2);
        }
        return o1.a(0);
    }

    @Override // com.google.android.exoplayer2.n1
    public boolean d() {
        return this.f12407x;
    }

    @Override // com.google.android.exoplayer2.n1, com.google.android.exoplayer2.p1
    public String f() {
        return "MetadataRenderer";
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
        S((a) message.obj);
        return true;
    }

    @Override // com.google.android.exoplayer2.n1
    public void o(long j6, long j7) {
        if (!this.f12407x && this.f12405v < 5) {
            this.f12401r.clear();
            t0 t0VarC = C();
            int iN = N(t0VarC, this.f12401r, false);
            if (iN == -4) {
                if (this.f12401r.isEndOfStream()) {
                    this.f12407x = true;
                } else {
                    e eVar = this.f12401r;
                    eVar.f12397h = this.f12408y;
                    eVar.g();
                    a aVarA = ((c) com.google.android.exoplayer2.util.s0.j(this.f12406w)).a(this.f12401r);
                    if (aVarA != null) {
                        ArrayList arrayList = new ArrayList(aVarA.h());
                        P(aVarA, arrayList);
                        if (!arrayList.isEmpty()) {
                            a aVar = new a(arrayList);
                            int i6 = this.f12404u;
                            int i7 = this.f12405v;
                            int i8 = (i6 + i7) % 5;
                            this.f12402s[i8] = aVar;
                            this.f12403t[i8] = this.f12401r.f3730d;
                            this.f12405v = i7 + 1;
                        }
                    }
                }
            } else if (iN == -5) {
                this.f12408y = ((s0) com.google.android.exoplayer2.util.a.e(t0VarC.f4569b)).f4188r;
            }
        }
        if (this.f12405v > 0) {
            long[] jArr = this.f12403t;
            int i9 = this.f12404u;
            if (jArr[i9] <= j6) {
                R((a) com.google.android.exoplayer2.util.s0.j(this.f12402s[i9]));
                a[] aVarArr = this.f12402s;
                int i10 = this.f12404u;
                aVarArr[i10] = null;
                this.f12404u = (i10 + 1) % 5;
                this.f12405v--;
            }
        }
    }

    public g(f fVar, Looper looper, d dVar) {
        super(4);
        this.f12399p = (f) com.google.android.exoplayer2.util.a.e(fVar);
        this.f12400q = looper == null ? null : com.google.android.exoplayer2.util.s0.w(looper, this);
        this.f12398o = (d) com.google.android.exoplayer2.util.a.e(dVar);
        this.f12401r = new e();
        this.f12402s = new a[5];
        this.f12403t = new long[5];
    }
}
