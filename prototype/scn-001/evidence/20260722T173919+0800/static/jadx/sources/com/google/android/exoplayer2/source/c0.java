package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.source.n;
import com.google.android.exoplayer2.source.p;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.c;
import com.google.android.exoplayer2.v0;
import defpackage.a80;
import defpackage.bs0;
import defpackage.eb2;
import defpackage.mf;
import defpackage.mp3;
import defpackage.n32;
import defpackage.nb3;
import defpackage.p54;
import defpackage.sv1;
import defpackage.td3;
import defpackage.w11;
import defpackage.x70;
import defpackage.xy3;
import defpackage.xz3;
import defpackage.yy1;
import defpackage.zy3;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
final class c0 implements n, Loader.b<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.a f9703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x70.a f9704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final xz3 f9705c;
    private final com.google.android.exoplayer2.upstream.c d;
    private final p.a e;
    private final zy3 f;
    private final long h;
    final v0 j;
    final boolean k;
    boolean l;
    byte[] m;
    int n;
    private final ArrayList<b> g = new ArrayList<>();
    final Loader i = new Loader("SingleSampleMediaPeriod");

    private final class b implements nb3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f9706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f9707b;

        private b() {
        }

        private void b() {
            if (this.f9707b) {
                return;
            }
            c0.this.e.i(eb2.k(c0.this.j.l), c0.this.j, 0, null, 0L);
            this.f9707b = true;
        }

        @Override // defpackage.nb3
        public void a() throws IOException {
            c0 c0Var = c0.this;
            if (c0Var.k) {
                return;
            }
            c0Var.i.a();
        }

        public void c() {
            if (this.f9706a == 2) {
                this.f9706a = 1;
            }
        }

        @Override // defpackage.nb3
        public int f(w11 w11Var, DecoderInputBuffer decoderInputBuffer, int i) {
            b();
            c0 c0Var = c0.this;
            boolean z = c0Var.l;
            if (z && c0Var.m == null) {
                this.f9706a = 2;
            }
            int i2 = this.f9706a;
            if (i2 == 2) {
                decoderInputBuffer.f(4);
                return -4;
            }
            if ((i & 2) != 0 || i2 == 0) {
                w11Var.f27270b = c0Var.j;
                this.f9706a = 1;
                return -5;
            }
            if (!z) {
                return -3;
            }
            mf.e(c0Var.m);
            decoderInputBuffer.f(1);
            decoderInputBuffer.e = 0L;
            if ((i & 4) == 0) {
                decoderInputBuffer.q(c0.this.n);
                ByteBuffer byteBuffer = decoderInputBuffer.f9360c;
                c0 c0Var2 = c0.this;
                byteBuffer.put(c0Var2.m, 0, c0Var2.n);
            }
            if ((i & 1) == 0) {
                this.f9706a = 2;
            }
            return -4;
        }

        @Override // defpackage.nb3
        public boolean isReady() {
            return c0.this.l;
        }

        @Override // defpackage.nb3
        public int p(long j) {
            b();
            if (j <= 0 || this.f9706a == 2) {
                return 0;
            }
            this.f9706a = 2;
            return 1;
        }
    }

    static final class c implements Loader.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f9709a = sv1.a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final com.google.android.exoplayer2.upstream.a f9710b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final mp3 f9711c;

        @Nullable
        private byte[] d;

        public c(com.google.android.exoplayer2.upstream.a aVar, x70 x70Var) {
            this.f9710b = aVar;
            this.f9711c = new mp3(x70Var);
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.e
        public void a() throws IOException {
            this.f9711c.r();
            try {
                this.f9711c.a(this.f9710b);
                int i = 0;
                while (i != -1) {
                    int iH = (int) this.f9711c.h();
                    byte[] bArr = this.d;
                    if (bArr == null) {
                        this.d = new byte[1024];
                    } else if (iH == bArr.length) {
                        this.d = Arrays.copyOf(bArr, bArr.length * 2);
                    }
                    mp3 mp3Var = this.f9711c;
                    byte[] bArr2 = this.d;
                    i = mp3Var.read(bArr2, iH, bArr2.length - iH);
                }
            } finally {
                a80.a(this.f9711c);
            }
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.e
        public void c() {
        }
    }

    public c0(com.google.android.exoplayer2.upstream.a aVar, x70.a aVar2, @Nullable xz3 xz3Var, v0 v0Var, long j, com.google.android.exoplayer2.upstream.c cVar, p.a aVar3, boolean z) {
        this.f9703a = aVar;
        this.f9704b = aVar2;
        this.f9705c = xz3Var;
        this.j = v0Var;
        this.h = j;
        this.d = cVar;
        this.e = aVar3;
        this.k = z;
        this.f = new zy3(new xy3(v0Var));
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public boolean b() {
        return this.i.j();
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public long c() {
        return (this.l || this.i.j()) ? Long.MIN_VALUE : 0L;
    }

    @Override // com.google.android.exoplayer2.source.n
    public long d(long j, td3 td3Var) {
        return j;
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public boolean e(long j) {
        if (this.l || this.i.j() || this.i.i()) {
            return false;
        }
        x70 x70VarA = this.f9704b.a();
        xz3 xz3Var = this.f9705c;
        if (xz3Var != null) {
            x70VarA.g(xz3Var);
        }
        c cVar = new c(this.f9703a, x70VarA);
        this.e.A(new sv1(cVar.f9709a, this.f9703a, this.i.n(cVar, this, this.d.b(1))), 1, -1, this.j, 0, null, 0L, this.h);
        return true;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void i(c cVar, long j, long j2, boolean z) {
        mp3 mp3Var = cVar.f9711c;
        sv1 sv1Var = new sv1(cVar.f9709a, cVar.f9710b, mp3Var.p(), mp3Var.q(), j, j2, mp3Var.h());
        this.d.d(cVar.f9709a);
        this.e.r(sv1Var, 1, -1, null, 0, null, 0L, this.h);
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public long g() {
        return this.l ? Long.MIN_VALUE : 0L;
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public void h(long j) {
    }

    @Override // com.google.android.exoplayer2.source.n
    public long j(bs0[] bs0VarArr, boolean[] zArr, nb3[] nb3VarArr, boolean[] zArr2, long j) {
        for (int i = 0; i < bs0VarArr.length; i++) {
            nb3 nb3Var = nb3VarArr[i];
            if (nb3Var != null && (bs0VarArr[i] == null || !zArr[i])) {
                this.g.remove(nb3Var);
                nb3VarArr[i] = null;
            }
            if (nb3VarArr[i] == null && bs0VarArr[i] != null) {
                b bVar = new b();
                this.g.add(bVar);
                nb3VarArr[i] = bVar;
                zArr2[i] = true;
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.n
    public long l(long j) {
        for (int i = 0; i < this.g.size(); i++) {
            this.g.get(i).c();
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.n
    public long m() {
        return -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.source.n
    public void n(n.a aVar, long j) {
        aVar.k(this);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void k(c cVar, long j, long j2) {
        this.n = (int) cVar.f9711c.h();
        this.m = (byte[]) mf.e(cVar.d);
        this.l = true;
        mp3 mp3Var = cVar.f9711c;
        sv1 sv1Var = new sv1(cVar.f9709a, cVar.f9710b, mp3Var.p(), mp3Var.q(), j, j2, this.n);
        this.d.d(cVar.f9709a);
        this.e.u(sv1Var, 1, -1, this.j, 0, null, 0L, this.h);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public Loader.c o(c cVar, long j, long j2, IOException iOException, int i) {
        Loader.c cVarH;
        mp3 mp3Var = cVar.f9711c;
        sv1 sv1Var = new sv1(cVar.f9709a, cVar.f9710b, mp3Var.p(), mp3Var.q(), j, j2, mp3Var.h());
        long jA = this.d.a(new c.C0438c(sv1Var, new n32(1, -1, this.j, 0, null, 0L, p54.i1(this.h)), iOException, i));
        boolean z = jA == -9223372036854775807L || i >= this.d.b(1);
        if (this.k && z) {
            yy1.j("SingleSampleMediaPeriod", "Loading failed, treating as end-of-stream.", iOException);
            this.l = true;
            cVarH = Loader.f;
        } else {
            cVarH = jA != -9223372036854775807L ? Loader.h(false, jA) : Loader.g;
        }
        Loader.c cVar2 = cVarH;
        boolean z2 = !cVar2.c();
        this.e.w(sv1Var, 1, -1, this.j, 0, null, 0L, this.h, iOException, z2);
        if (z2) {
            this.d.d(cVar.f9709a);
        }
        return cVar2;
    }

    @Override // com.google.android.exoplayer2.source.n
    public void r() {
    }

    public void s() {
        this.i.l();
    }

    @Override // com.google.android.exoplayer2.source.n
    public zy3 t() {
        return this.f;
    }

    @Override // com.google.android.exoplayer2.source.n
    public void u(long j, boolean z) {
    }
}
