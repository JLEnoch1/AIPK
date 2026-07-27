package com.google.android.exoplayer2.metadata;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.f;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.v0;
import defpackage.da2;
import defpackage.ea2;
import defpackage.fa2;
import defpackage.ga2;
import defpackage.mf;
import defpackage.p54;
import defpackage.w11;
import defpackage.w53;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends f implements Handler.Callback {
    private final ea2 n;
    private final ga2 o;

    @Nullable
    private final Handler p;
    private final fa2 q;
    private final boolean r;

    @Nullable
    private da2 s;
    private boolean t;
    private boolean u;
    private long v;

    @Nullable
    private Metadata w;
    private long x;

    public a(ga2 ga2Var, @Nullable Looper looper) {
        this(ga2Var, looper, ea2.f20426a);
    }

    private void P(Metadata metadata, List<Metadata.Entry> list) {
        for (int i = 0; i < metadata.e(); i++) {
            v0 v0VarM = metadata.d(i).M();
            if (v0VarM == null || !this.n.a(v0VarM)) {
                list.add(metadata.d(i));
            } else {
                da2 da2VarB = this.n.b(v0VarM);
                byte[] bArr = (byte[]) mf.e(metadata.d(i).l0());
                this.q.g();
                this.q.q(bArr.length);
                ((ByteBuffer) p54.j(this.q.f9360c)).put(bArr);
                this.q.r();
                Metadata metadataA = da2VarB.a(this.q);
                if (metadataA != null) {
                    P(metadataA, list);
                }
            }
        }
    }

    @SideEffectFree
    private long Q(long j) {
        mf.g(j != -9223372036854775807L);
        mf.g(this.x != -9223372036854775807L);
        return j - this.x;
    }

    private void R(Metadata metadata) {
        Handler handler = this.p;
        if (handler != null) {
            handler.obtainMessage(0, metadata).sendToTarget();
        } else {
            S(metadata);
        }
    }

    private void S(Metadata metadata) {
        this.o.onMetadata(metadata);
    }

    private boolean T(long j) {
        boolean z;
        Metadata metadata = this.w;
        if (metadata == null || (!this.r && metadata.f9564b > Q(j))) {
            z = false;
        } else {
            R(this.w);
            this.w = null;
            z = true;
        }
        if (this.t && this.w == null) {
            this.u = true;
        }
        return z;
    }

    private void U() {
        if (this.t || this.w != null) {
            return;
        }
        this.q.g();
        w11 w11VarA = A();
        int iM = M(w11VarA, this.q, 0);
        if (iM != -4) {
            if (iM == -5) {
                this.v = ((v0) mf.e(w11VarA.f27270b)).p;
            }
        } else {
            if (this.q.l()) {
                this.t = true;
                return;
            }
            fa2 fa2Var = this.q;
            fa2Var.i = this.v;
            fa2Var.r();
            Metadata metadataA = ((da2) p54.j(this.s)).a(this.q);
            if (metadataA != null) {
                ArrayList arrayList = new ArrayList(metadataA.e());
                P(metadataA, arrayList);
                if (arrayList.isEmpty()) {
                    return;
                }
                this.w = new Metadata(Q(this.q.e), arrayList);
            }
        }
    }

    @Override // com.google.android.exoplayer2.f
    protected void F() {
        this.w = null;
        this.s = null;
        this.x = -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.f
    protected void H(long j, boolean z) {
        this.w = null;
        this.t = false;
        this.u = false;
    }

    @Override // com.google.android.exoplayer2.f
    protected void L(v0[] v0VarArr, long j, long j2) {
        this.s = this.n.b(v0VarArr[0]);
        Metadata metadata = this.w;
        if (metadata != null) {
            this.w = metadata.c((metadata.f9564b + this.x) - j2);
        }
        this.x = j2;
    }

    @Override // defpackage.x53
    public int a(v0 v0Var) {
        if (this.n.a(v0Var)) {
            return w53.a(v0Var.G == 0 ? 4 : 2);
        }
        return w53.a(0);
    }

    @Override // com.google.android.exoplayer2.c2
    public boolean c() {
        return this.u;
    }

    @Override // com.google.android.exoplayer2.c2, defpackage.x53
    public String getName() {
        return "MetadataRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 0) {
            throw new IllegalStateException();
        }
        S((Metadata) message.obj);
        return true;
    }

    @Override // com.google.android.exoplayer2.c2
    public boolean isReady() {
        return true;
    }

    @Override // com.google.android.exoplayer2.c2
    public void s(long j, long j2) {
        boolean zT = true;
        while (zT) {
            U();
            zT = T(j);
        }
    }

    public a(ga2 ga2Var, @Nullable Looper looper, ea2 ea2Var) {
        this(ga2Var, looper, ea2Var, false);
    }

    public a(ga2 ga2Var, @Nullable Looper looper, ea2 ea2Var, boolean z) {
        super(5);
        this.o = (ga2) mf.e(ga2Var);
        this.p = looper == null ? null : p54.v(looper, this);
        this.n = (ea2) mf.e(ea2Var);
        this.r = z;
        this.q = new fa2();
        this.x = -9223372036854775807L;
    }
}
