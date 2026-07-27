package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.google.android.exoplayer2.decoder.DecoderException;
import com.google.android.exoplayer2.f;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.v0;
import com.google.common.collect.ImmutableList;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: loaded from: classes3.dex */
public final class qv3 extends f implements Handler.Callback {
    private int A;
    private long B;
    private long C;
    private long D;

    @Nullable
    private final Handler n;
    private final pv3 o;
    private final wq3 p;
    private final w11 q;
    private boolean r;
    private boolean s;
    private boolean t;
    private int u;

    @Nullable
    private v0 v;

    @Nullable
    private vq3 w;

    @Nullable
    private yq3 x;

    @Nullable
    private zq3 y;

    @Nullable
    private zq3 z;

    public qv3(pv3 pv3Var, @Nullable Looper looper) {
        this(pv3Var, looper, wq3.f27532a);
    }

    private void P() {
        a0(new l60(ImmutableList.of(), S(this.D)));
    }

    @RequiresNonNull({MediaFormat.KEY_SUBTITLE})
    @SideEffectFree
    private long Q(long j) {
        int iA = this.y.a(j);
        if (iA == 0 || this.y.e() == 0) {
            return this.y.f2049b;
        }
        if (iA != -1) {
            return this.y.d(iA - 1);
        }
        return this.y.d(r2.e() - 1);
    }

    private long R() {
        if (this.A == -1) {
            return LocationRequestCompat.PASSIVE_INTERVAL;
        }
        mf.e(this.y);
        return this.A >= this.y.e() ? LocationRequestCompat.PASSIVE_INTERVAL : this.y.d(this.A);
    }

    @SideEffectFree
    private long S(long j) {
        mf.g(j != -9223372036854775807L);
        mf.g(this.C != -9223372036854775807L);
        return j - this.C;
    }

    private void T(SubtitleDecoderException subtitleDecoderException) {
        yy1.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.v, subtitleDecoderException);
        P();
        Y();
    }

    private void U() {
        this.t = true;
        this.w = this.p.b((v0) mf.e(this.v));
    }

    private void V(l60 l60Var) {
        this.o.onCues(l60Var.f23824a);
        this.o.onCues(l60Var);
    }

    private void W() {
        this.x = null;
        this.A = -1;
        zq3 zq3Var = this.y;
        if (zq3Var != null) {
            zq3Var.p();
            this.y = null;
        }
        zq3 zq3Var2 = this.z;
        if (zq3Var2 != null) {
            zq3Var2.p();
            this.z = null;
        }
    }

    private void X() {
        W();
        ((vq3) mf.e(this.w)).release();
        this.w = null;
        this.u = 0;
    }

    private void Y() {
        X();
        U();
    }

    private void a0(l60 l60Var) {
        Handler handler = this.n;
        if (handler != null) {
            handler.obtainMessage(0, l60Var).sendToTarget();
        } else {
            V(l60Var);
        }
    }

    @Override // com.google.android.exoplayer2.f
    protected void F() {
        this.v = null;
        this.B = -9223372036854775807L;
        P();
        this.C = -9223372036854775807L;
        this.D = -9223372036854775807L;
        X();
    }

    @Override // com.google.android.exoplayer2.f
    protected void H(long j, boolean z) {
        this.D = j;
        P();
        this.r = false;
        this.s = false;
        this.B = -9223372036854775807L;
        if (this.u != 0) {
            Y();
        } else {
            W();
            ((vq3) mf.e(this.w)).flush();
        }
    }

    @Override // com.google.android.exoplayer2.f
    protected void L(v0[] v0VarArr, long j, long j2) {
        this.C = j2;
        this.v = v0VarArr[0];
        if (this.w != null) {
            this.u = 1;
        } else {
            U();
        }
    }

    public void Z(long j) {
        mf.g(m());
        this.B = j;
    }

    @Override // defpackage.x53
    public int a(v0 v0Var) {
        if (this.p.a(v0Var)) {
            return w53.a(v0Var.G == 0 ? 4 : 2);
        }
        return eb2.r(v0Var.l) ? w53.a(1) : w53.a(0);
    }

    @Override // com.google.android.exoplayer2.c2
    public boolean c() {
        return this.s;
    }

    @Override // com.google.android.exoplayer2.c2, defpackage.x53
    public String getName() {
        return "TextRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 0) {
            throw new IllegalStateException();
        }
        V((l60) message.obj);
        return true;
    }

    @Override // com.google.android.exoplayer2.c2
    public boolean isReady() {
        return true;
    }

    @Override // com.google.android.exoplayer2.c2
    public void s(long j, long j2) throws DecoderException {
        boolean z;
        this.D = j;
        if (m()) {
            long j3 = this.B;
            if (j3 != -9223372036854775807L && j >= j3) {
                W();
                this.s = true;
            }
        }
        if (this.s) {
            return;
        }
        if (this.z == null) {
            ((vq3) mf.e(this.w)).a(j);
            try {
                this.z = ((vq3) mf.e(this.w)).b();
            } catch (SubtitleDecoderException e) {
                T(e);
                return;
            }
        }
        if (getState() != 2) {
            return;
        }
        if (this.y != null) {
            long jR = R();
            z = false;
            while (jR <= j) {
                this.A++;
                jR = R();
                z = true;
            }
        } else {
            z = false;
        }
        zq3 zq3Var = this.z;
        if (zq3Var != null) {
            if (zq3Var.l()) {
                if (!z && R() == LocationRequestCompat.PASSIVE_INTERVAL) {
                    if (this.u == 2) {
                        Y();
                    } else {
                        W();
                        this.s = true;
                    }
                }
            } else if (zq3Var.f2049b <= j) {
                zq3 zq3Var2 = this.y;
                if (zq3Var2 != null) {
                    zq3Var2.p();
                }
                this.A = zq3Var.a(j);
                this.y = zq3Var;
                this.z = null;
                z = true;
            }
        }
        if (z) {
            mf.e(this.y);
            a0(new l60(this.y.c(j), S(Q(j))));
        }
        if (this.u == 2) {
            return;
        }
        while (!this.r) {
            try {
                yq3 yq3VarD = this.x;
                if (yq3VarD == null) {
                    yq3VarD = ((vq3) mf.e(this.w)).d();
                    if (yq3VarD == null) {
                        return;
                    } else {
                        this.x = yq3VarD;
                    }
                }
                if (this.u == 1) {
                    yq3VarD.o(4);
                    ((vq3) mf.e(this.w)).c(yq3VarD);
                    this.x = null;
                    this.u = 2;
                    return;
                }
                int iM = M(this.q, yq3VarD, 0);
                if (iM == -4) {
                    if (yq3VarD.l()) {
                        this.r = true;
                        this.t = false;
                    } else {
                        v0 v0Var = this.q.f27270b;
                        if (v0Var == null) {
                            return;
                        }
                        yq3VarD.i = v0Var.p;
                        yq3VarD.r();
                        this.t &= !yq3VarD.n();
                    }
                    if (!this.t) {
                        ((vq3) mf.e(this.w)).c(yq3VarD);
                        this.x = null;
                    }
                } else if (iM == -3) {
                    return;
                }
            } catch (SubtitleDecoderException e2) {
                T(e2);
                return;
            }
        }
    }

    public qv3(pv3 pv3Var, @Nullable Looper looper, wq3 wq3Var) {
        super(3);
        this.o = (pv3) mf.e(pv3Var);
        this.n = looper == null ? null : p54.v(looper, this);
        this.p = wq3Var;
        this.q = new w11();
        this.B = -9223372036854775807L;
        this.C = -9223372036854775807L;
        this.D = -9223372036854775807L;
    }
}
