package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.os.Handler;
import android.util.SparseIntArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.h;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.source.a0;
import com.google.android.exoplayer2.source.b0;
import com.google.android.exoplayer2.source.hls.b;
import com.google.android.exoplayer2.source.p;
import com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.c;
import com.google.android.exoplayer2.v0;
import com.google.common.collect.ImmutableList;
import defpackage.bs0;
import defpackage.bz3;
import defpackage.cq2;
import defpackage.cz3;
import defpackage.eb2;
import defpackage.jz3;
import defpackage.mf;
import defpackage.n32;
import defpackage.nb3;
import defpackage.p54;
import defpackage.pm0;
import defpackage.ps0;
import defpackage.qw;
import defpackage.sd3;
import defpackage.sv1;
import defpackage.t70;
import defpackage.td3;
import defpackage.u5;
import defpackage.vp0;
import defpackage.w11;
import defpackage.xy3;
import defpackage.yy1;
import defpackage.zy3;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes3.dex */
public final class i implements Loader.b<qw>, Loader.f, b0, ps0, a0.d {
    private static final Set<Integer> Y = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    private int A;
    private int B;
    private boolean C;
    private boolean D;
    private int E;
    private v0 F;

    @Nullable
    private v0 G;
    private boolean H;
    private zy3 I;
    private Set<xy3> J;
    private int[] K;
    private int L;
    private boolean M;
    private boolean[] N;
    private boolean[] O;
    private long P;
    private long Q;
    private boolean R;
    private boolean S;
    private boolean T;
    private boolean U;
    private long V;

    @Nullable
    private DrmInitData W;

    @Nullable
    private com.google.android.exoplayer2.source.hls.d X;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9797b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f9798c;
    private final com.google.android.exoplayer2.source.hls.b d;
    private final u5 e;

    @Nullable
    private final v0 f;
    private final com.google.android.exoplayer2.drm.i g;
    private final h.a h;
    private final com.google.android.exoplayer2.upstream.c i;
    private final p.a k;
    private final int l;
    private final ArrayList<com.google.android.exoplayer2.source.hls.d> n;
    private final List<com.google.android.exoplayer2.source.hls.d> o;
    private final Runnable p;
    private final Runnable q;
    private final Handler r;
    private final ArrayList<f> s;
    private final Map<String, DrmInitData> t;

    @Nullable
    private qw u;
    private d[] v;
    private Set<Integer> x;
    private SparseIntArray y;
    private cz3 z;
    private final Loader j = new Loader("Loader:HlsSampleStreamWrapper");
    private final b.C0429b m = new b.C0429b();
    private int[] w = new int[0];

    public interface b extends b0.a<i> {
        void i(Uri uri);

        void onPrepared();
    }

    private static class c implements cz3 {
        private static final v0 g = new v0.b().g0("application/id3").G();
        private static final v0 h = new v0.b().g0("application/x-emsg").G();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final vp0 f9799a = new vp0();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final cz3 f9800b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final v0 f9801c;
        private v0 d;
        private byte[] e;
        private int f;

        public c(cz3 cz3Var, int i) {
            this.f9800b = cz3Var;
            if (i == 1) {
                this.f9801c = g;
            } else {
                if (i != 3) {
                    throw new IllegalArgumentException("Unknown metadataType: " + i);
                }
                this.f9801c = h;
            }
            this.e = new byte[0];
            this.f = 0;
        }

        private boolean g(EventMessage eventMessage) {
            v0 v0VarM = eventMessage.M();
            return v0VarM != null && p54.c(this.f9801c.l, v0VarM.l);
        }

        private void h(int i) {
            byte[] bArr = this.e;
            if (bArr.length < i) {
                this.e = Arrays.copyOf(bArr, i + (i / 2));
            }
        }

        private cq2 i(int i, int i2) {
            int i3 = this.f - i2;
            cq2 cq2Var = new cq2(Arrays.copyOfRange(this.e, i3 - i, i3));
            byte[] bArr = this.e;
            System.arraycopy(bArr, i3, bArr, 0, i2);
            this.f = i2;
            return cq2Var;
        }

        @Override // defpackage.cz3
        public /* synthetic */ void a(cq2 cq2Var, int i) {
            bz3.b(this, cq2Var, i);
        }

        @Override // defpackage.cz3
        public void b(long j, int i, int i2, int i3, @Nullable cz3.a aVar) {
            mf.e(this.d);
            cq2 cq2VarI = i(i2, i3);
            if (!p54.c(this.d.l, this.f9801c.l)) {
                if (!"application/x-emsg".equals(this.d.l)) {
                    yy1.i("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.d.l);
                    return;
                }
                EventMessage eventMessageC = this.f9799a.c(cq2VarI);
                if (!g(eventMessageC)) {
                    yy1.i("HlsSampleStreamWrapper", String.format("Ignoring EMSG. Expected it to contain wrapped %s but actual wrapped format: %s", this.f9801c.l, eventMessageC.M()));
                    return;
                }
                cq2VarI = new cq2((byte[]) mf.e(eventMessageC.l0()));
            }
            int iA = cq2VarI.a();
            this.f9800b.a(cq2VarI, iA);
            this.f9800b.b(j, i, iA, i3, aVar);
        }

        @Override // defpackage.cz3
        public void c(cq2 cq2Var, int i, int i2) {
            h(this.f + i);
            cq2Var.j(this.e, this.f, i);
            this.f += i;
        }

        @Override // defpackage.cz3
        public void d(v0 v0Var) {
            this.d = v0Var;
            this.f9800b.d(this.f9801c);
        }

        @Override // defpackage.cz3
        public /* synthetic */ int e(t70 t70Var, int i, boolean z) {
            return bz3.a(this, t70Var, i, z);
        }

        @Override // defpackage.cz3
        public int f(t70 t70Var, int i, boolean z, int i2) throws IOException {
            h(this.f + i);
            int i3 = t70Var.read(this.e, this.f, i);
            if (i3 != -1) {
                this.f += i3;
                return i3;
            }
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
    }

    private static final class d extends a0 {
        private final Map<String, DrmInitData> H;

        @Nullable
        private DrmInitData I;

        @Nullable
        private Metadata h0(@Nullable Metadata metadata) {
            if (metadata == null) {
                return null;
            }
            int iE = metadata.e();
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= iE) {
                    i2 = -1;
                    break;
                }
                Metadata.Entry entryD = metadata.d(i2);
                if ((entryD instanceof PrivFrame) && "com.apple.streaming.transportStreamTimestamp".equals(((PrivFrame) entryD).f9597b)) {
                    break;
                }
                i2++;
            }
            if (i2 == -1) {
                return metadata;
            }
            if (iE == 1) {
                return null;
            }
            Metadata.Entry[] entryArr = new Metadata.Entry[iE - 1];
            while (i < iE) {
                if (i != i2) {
                    entryArr[i < i2 ? i : i - 1] = metadata.d(i);
                }
                i++;
            }
            return new Metadata(entryArr);
        }

        @Override // com.google.android.exoplayer2.source.a0, defpackage.cz3
        public void b(long j, int i, int i2, int i3, @Nullable cz3.a aVar) {
            super.b(j, i, i2, i3, aVar);
        }

        public void i0(@Nullable DrmInitData drmInitData) {
            this.I = drmInitData;
            I();
        }

        public void j0(com.google.android.exoplayer2.source.hls.d dVar) {
            f0(dVar.k);
        }

        @Override // com.google.android.exoplayer2.source.a0
        public v0 w(v0 v0Var) {
            DrmInitData drmInitData;
            DrmInitData drmInitData2 = this.I;
            if (drmInitData2 == null) {
                drmInitData2 = v0Var.o;
            }
            if (drmInitData2 != null && (drmInitData = this.H.get(drmInitData2.f9383c)) != null) {
                drmInitData2 = drmInitData;
            }
            Metadata metadataH0 = h0(v0Var.j);
            if (drmInitData2 != v0Var.o || metadataH0 != v0Var.j) {
                v0Var = v0Var.b().O(drmInitData2).Z(metadataH0).G();
            }
            return super.w(v0Var);
        }

        private d(u5 u5Var, com.google.android.exoplayer2.drm.i iVar, h.a aVar, Map<String, DrmInitData> map) {
            super(u5Var, iVar, aVar);
            this.H = map;
        }
    }

    public i(String str, int i, b bVar, com.google.android.exoplayer2.source.hls.b bVar2, Map<String, DrmInitData> map, u5 u5Var, long j, @Nullable v0 v0Var, com.google.android.exoplayer2.drm.i iVar, h.a aVar, com.google.android.exoplayer2.upstream.c cVar, p.a aVar2, int i2) {
        this.f9796a = str;
        this.f9797b = i;
        this.f9798c = bVar;
        this.d = bVar2;
        this.t = map;
        this.e = u5Var;
        this.f = v0Var;
        this.g = iVar;
        this.h = aVar;
        this.i = cVar;
        this.k = aVar2;
        this.l = i2;
        Set<Integer> set = Y;
        this.x = new HashSet(set.size());
        this.y = new SparseIntArray(set.size());
        this.v = new d[0];
        this.O = new boolean[0];
        this.N = new boolean[0];
        ArrayList<com.google.android.exoplayer2.source.hls.d> arrayList = new ArrayList<>();
        this.n = arrayList;
        this.o = Collections.unmodifiableList(arrayList);
        this.s = new ArrayList<>();
        this.p = new Runnable() { // from class: com.google.android.exoplayer2.source.hls.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f9794a.T();
            }
        };
        this.q = new Runnable() { // from class: com.google.android.exoplayer2.source.hls.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f9795a.c0();
            }
        };
        this.r = p54.w();
        this.P = j;
        this.Q = j;
    }

    private boolean A(int i) {
        for (int i2 = i; i2 < this.n.size(); i2++) {
            if (this.n.get(i2).n) {
                return false;
            }
        }
        com.google.android.exoplayer2.source.hls.d dVar = this.n.get(i);
        for (int i3 = 0; i3 < this.v.length; i3++) {
            if (this.v[i3].C() > dVar.m(i3)) {
                return false;
            }
        }
        return true;
    }

    private static pm0 C(int i, int i2) {
        yy1.i("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new pm0();
    }

    private a0 D(int i, int i2) {
        int length = this.v.length;
        boolean z = true;
        if (i2 != 1 && i2 != 2) {
            z = false;
        }
        d dVar = new d(this.e, this.g, this.h, this.t);
        dVar.b0(this.P);
        if (z) {
            dVar.i0(this.W);
        }
        dVar.a0(this.V);
        com.google.android.exoplayer2.source.hls.d dVar2 = this.X;
        if (dVar2 != null) {
            dVar.j0(dVar2);
        }
        dVar.d0(this);
        int i3 = length + 1;
        int[] iArrCopyOf = Arrays.copyOf(this.w, i3);
        this.w = iArrCopyOf;
        iArrCopyOf[length] = i;
        this.v = (d[]) p54.H0(this.v, dVar);
        boolean[] zArrCopyOf = Arrays.copyOf(this.O, i3);
        this.O = zArrCopyOf;
        zArrCopyOf[length] = z;
        this.M |= z;
        this.x.add(Integer.valueOf(i2));
        this.y.append(i2, length);
        if (M(i2) > M(this.A)) {
            this.B = length;
            this.A = i2;
        }
        this.N = Arrays.copyOf(this.N, i3);
        return dVar;
    }

    private zy3 E(xy3[] xy3VarArr) {
        for (int i = 0; i < xy3VarArr.length; i++) {
            xy3 xy3Var = xy3VarArr[i];
            v0[] v0VarArr = new v0[xy3Var.f27904a];
            for (int i2 = 0; i2 < xy3Var.f27904a; i2++) {
                v0 v0VarC = xy3Var.c(i2);
                v0VarArr[i2] = v0VarC.c(this.g.a(v0VarC));
            }
            xy3VarArr[i] = new xy3(xy3Var.f27905b, v0VarArr);
        }
        return new zy3(xy3VarArr);
    }

    private static v0 F(@Nullable v0 v0Var, v0 v0Var2, boolean z) {
        String strD;
        String strG;
        if (v0Var == null) {
            return v0Var2;
        }
        int iK = eb2.k(v0Var2.l);
        if (p54.K(v0Var.i, iK) == 1) {
            strD = p54.L(v0Var.i, iK);
            strG = eb2.g(strD);
        } else {
            strD = eb2.d(v0Var.i, v0Var2.l);
            strG = v0Var2.l;
        }
        v0.b bVarK = v0Var2.b().U(v0Var.f10199a).W(v0Var.f10200b).X(v0Var.f10201c).i0(v0Var.d).e0(v0Var.e).I(z ? v0Var.f : -1).b0(z ? v0Var.g : -1).K(strD);
        if (iK == 2) {
            bVarK.n0(v0Var.q).S(v0Var.r).R(v0Var.s);
        }
        if (strG != null) {
            bVarK.g0(strG);
        }
        int i = v0Var.y;
        if (i != -1 && iK == 1) {
            bVarK.J(i);
        }
        Metadata metadataB = v0Var.j;
        if (metadataB != null) {
            Metadata metadata = v0Var2.j;
            if (metadata != null) {
                metadataB = metadata.b(metadataB);
            }
            bVarK.Z(metadataB);
        }
        return bVarK.G();
    }

    private void G(int i) {
        mf.g(!this.j.j());
        while (true) {
            if (i >= this.n.size()) {
                i = -1;
                break;
            } else if (A(i)) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        long j = K().h;
        com.google.android.exoplayer2.source.hls.d dVarH = H(i);
        if (this.n.isEmpty()) {
            this.Q = this.P;
        } else {
            ((com.google.android.exoplayer2.source.hls.d) com.google.common.collect.b0.g(this.n)).o();
        }
        this.T = false;
        this.k.D(this.A, dVarH.g, j);
    }

    private com.google.android.exoplayer2.source.hls.d H(int i) {
        com.google.android.exoplayer2.source.hls.d dVar = this.n.get(i);
        ArrayList<com.google.android.exoplayer2.source.hls.d> arrayList = this.n;
        p54.Q0(arrayList, i, arrayList.size());
        for (int i2 = 0; i2 < this.v.length; i2++) {
            this.v[i2].u(dVar.m(i2));
        }
        return dVar;
    }

    private boolean I(com.google.android.exoplayer2.source.hls.d dVar) {
        int i = dVar.k;
        int length = this.v.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (this.N[i2] && this.v[i2].Q() == i) {
                return false;
            }
        }
        return true;
    }

    private static boolean J(v0 v0Var, v0 v0Var2) {
        String str = v0Var.l;
        String str2 = v0Var2.l;
        int iK = eb2.k(str);
        if (iK != 3) {
            return iK == eb2.k(str2);
        }
        if (p54.c(str, str2)) {
            return !("application/cea-608".equals(str) || "application/cea-708".equals(str)) || v0Var.D == v0Var2.D;
        }
        return false;
    }

    private com.google.android.exoplayer2.source.hls.d K() {
        return this.n.get(r0.size() - 1);
    }

    @Nullable
    private cz3 L(int i, int i2) {
        mf.a(Y.contains(Integer.valueOf(i2)));
        int i3 = this.y.get(i2, -1);
        if (i3 == -1) {
            return null;
        }
        if (this.x.add(Integer.valueOf(i2))) {
            this.w[i3] = i;
        }
        return this.w[i3] == i ? this.v[i3] : C(i, i2);
    }

    private static int M(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return 3;
    }

    private void N(com.google.android.exoplayer2.source.hls.d dVar) {
        this.X = dVar;
        this.F = dVar.d;
        this.Q = -9223372036854775807L;
        this.n.add(dVar);
        ImmutableList.a aVarBuilder = ImmutableList.builder();
        for (d dVar2 : this.v) {
            aVarBuilder.a(Integer.valueOf(dVar2.G()));
        }
        dVar.n(this, aVarBuilder.l());
        for (d dVar3 : this.v) {
            dVar3.j0(dVar);
            if (dVar.n) {
                dVar3.g0();
            }
        }
    }

    private static boolean O(qw qwVar) {
        return qwVar instanceof com.google.android.exoplayer2.source.hls.d;
    }

    private boolean P() {
        return this.Q != -9223372036854775807L;
    }

    @EnsuresNonNull({"trackGroupToSampleQueueIndex"})
    @RequiresNonNull({"trackGroups"})
    private void S() {
        int i = this.I.f28813a;
        int[] iArr = new int[i];
        this.K = iArr;
        Arrays.fill(iArr, -1);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = 0;
            while (true) {
                d[] dVarArr = this.v;
                if (i3 >= dVarArr.length) {
                    break;
                }
                if (J((v0) mf.i(dVarArr[i3].F()), this.I.b(i2).c(0))) {
                    this.K[i2] = i3;
                    break;
                }
                i3++;
            }
        }
        Iterator<f> it = this.s.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T() {
        if (!this.H && this.K == null && this.C) {
            for (d dVar : this.v) {
                if (dVar.F() == null) {
                    return;
                }
            }
            if (this.I != null) {
                S();
                return;
            }
            z();
            l0();
            this.f9798c.onPrepared();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0() {
        this.C = true;
        T();
    }

    private void g0() {
        for (d dVar : this.v) {
            dVar.W(this.R);
        }
        this.R = false;
    }

    private boolean h0(long j) {
        int length = this.v.length;
        for (int i = 0; i < length; i++) {
            if (!this.v[i].Z(j, false) && (this.O[i] || !this.M)) {
                return false;
            }
        }
        return true;
    }

    @RequiresNonNull({"trackGroups", "optionalTrackGroups"})
    private void l0() {
        this.D = true;
    }

    private void q0(nb3[] nb3VarArr) {
        this.s.clear();
        for (nb3 nb3Var : nb3VarArr) {
            if (nb3Var != null) {
                this.s.add((f) nb3Var);
            }
        }
    }

    @EnsuresNonNull({"trackGroups", "optionalTrackGroups"})
    private void x() {
        mf.g(this.D);
        mf.e(this.I);
        mf.e(this.J);
    }

    @EnsuresNonNull({"trackGroups", "optionalTrackGroups", "trackGroupToSampleQueueIndex"})
    private void z() {
        v0 v0Var;
        int length = this.v.length;
        int i = 0;
        int i2 = -2;
        int i3 = -1;
        while (true) {
            if (i >= length) {
                break;
            }
            String str = ((v0) mf.i(this.v[i].F())).l;
            int i4 = eb2.s(str) ? 2 : eb2.o(str) ? 1 : eb2.r(str) ? 3 : -2;
            if (M(i4) > M(i2)) {
                i3 = i;
                i2 = i4;
            } else if (i4 == i2 && i3 != -1) {
                i3 = -1;
            }
            i++;
        }
        xy3 xy3VarJ = this.d.j();
        int i5 = xy3VarJ.f27904a;
        this.L = -1;
        this.K = new int[length];
        for (int i6 = 0; i6 < length; i6++) {
            this.K[i6] = i6;
        }
        xy3[] xy3VarArr = new xy3[length];
        int i7 = 0;
        while (i7 < length) {
            v0 v0Var2 = (v0) mf.i(this.v[i7].F());
            if (i7 == i3) {
                v0[] v0VarArr = new v0[i5];
                for (int i8 = 0; i8 < i5; i8++) {
                    v0 v0VarC = xy3VarJ.c(i8);
                    if (i2 == 1 && (v0Var = this.f) != null) {
                        v0VarC = v0VarC.k(v0Var);
                    }
                    v0VarArr[i8] = i5 == 1 ? v0Var2.k(v0VarC) : F(v0VarC, v0Var2, true);
                }
                xy3VarArr[i7] = new xy3(this.f9796a, v0VarArr);
                this.L = i7;
            } else {
                v0 v0Var3 = (i2 == 2 && eb2.o(v0Var2.l)) ? this.f : null;
                StringBuilder sb = new StringBuilder();
                sb.append(this.f9796a);
                sb.append(":muxed:");
                sb.append(i7 < i3 ? i7 : i7 - 1);
                xy3VarArr[i7] = new xy3(sb.toString(), F(v0Var3, v0Var2, false));
            }
            i7++;
        }
        this.I = E(xy3VarArr);
        mf.g(this.J == null);
        this.J = Collections.emptySet();
    }

    public void B() {
        if (this.D) {
            return;
        }
        e(this.P);
    }

    public boolean Q(int i) {
        return !P() && this.v[i].K(this.T);
    }

    public boolean R() {
        return this.A == 2;
    }

    public void U() throws IOException {
        this.j.a();
        this.d.n();
    }

    public void V(int i) throws IOException {
        U();
        this.v[i].N();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public void i(qw qwVar, long j, long j2, boolean z) {
        this.u = null;
        sv1 sv1Var = new sv1(qwVar.f25726a, qwVar.f25727b, qwVar.f(), qwVar.e(), j, j2, qwVar.b());
        this.i.d(qwVar.f25726a);
        this.k.r(sv1Var, qwVar.f25728c, this.f9797b, qwVar.d, qwVar.e, qwVar.f, qwVar.g, qwVar.h);
        if (z) {
            return;
        }
        if (P() || this.E == 0) {
            g0();
        }
        if (this.E > 0) {
            this.f9798c.f(this);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public void k(qw qwVar, long j, long j2) {
        this.u = null;
        this.d.p(qwVar);
        sv1 sv1Var = new sv1(qwVar.f25726a, qwVar.f25727b, qwVar.f(), qwVar.e(), j, j2, qwVar.b());
        this.i.d(qwVar.f25726a);
        this.k.u(sv1Var, qwVar.f25728c, this.f9797b, qwVar.d, qwVar.e, qwVar.f, qwVar.g, qwVar.h);
        if (this.D) {
            this.f9798c.f(this);
        } else {
            e(this.P);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public Loader.c o(qw qwVar, long j, long j2, IOException iOException, int i) {
        Loader.c cVarH;
        int i2;
        boolean zO = O(qwVar);
        if (zO && !((com.google.android.exoplayer2.source.hls.d) qwVar).q() && (iOException instanceof HttpDataSource$InvalidResponseCodeException) && ((i2 = ((HttpDataSource$InvalidResponseCodeException) iOException).responseCode) == 410 || i2 == 404)) {
            return Loader.d;
        }
        long jB = qwVar.b();
        sv1 sv1Var = new sv1(qwVar.f25726a, qwVar.f25727b, qwVar.f(), qwVar.e(), j, j2, jB);
        c.C0438c c0438c = new c.C0438c(sv1Var, new n32(qwVar.f25728c, this.f9797b, qwVar.d, qwVar.e, qwVar.f, p54.i1(qwVar.g), p54.i1(qwVar.h)), iOException, i);
        c.b bVarC = this.i.c(jz3.c(this.d.k()), c0438c);
        boolean zM = (bVarC == null || bVarC.f10141a != 2) ? false : this.d.m(qwVar, bVarC.f10142b);
        if (zM) {
            if (zO && jB == 0) {
                ArrayList<com.google.android.exoplayer2.source.hls.d> arrayList = this.n;
                mf.g(arrayList.remove(arrayList.size() - 1) == qwVar);
                if (this.n.isEmpty()) {
                    this.Q = this.P;
                } else {
                    ((com.google.android.exoplayer2.source.hls.d) com.google.common.collect.b0.g(this.n)).o();
                }
            }
            cVarH = Loader.f;
        } else {
            long jA = this.i.a(c0438c);
            cVarH = jA != -9223372036854775807L ? Loader.h(false, jA) : Loader.g;
        }
        Loader.c cVar = cVarH;
        boolean z = !cVar.c();
        this.k.w(sv1Var, qwVar.f25728c, this.f9797b, qwVar.d, qwVar.e, qwVar.f, qwVar.g, qwVar.h, iOException, z);
        if (z) {
            this.u = null;
            this.i.d(qwVar.f25726a);
        }
        if (zM) {
            if (this.D) {
                this.f9798c.f(this);
            } else {
                e(this.P);
            }
        }
        return cVar;
    }

    public void Z() {
        this.x.clear();
    }

    @Override // com.google.android.exoplayer2.source.a0.d
    public void a(v0 v0Var) {
        this.r.post(this.p);
    }

    public boolean a0(Uri uri, c.C0438c c0438c, boolean z) {
        c.b bVarC;
        if (!this.d.o(uri)) {
            return true;
        }
        long j = (z || (bVarC = this.i.c(jz3.c(this.d.k()), c0438c)) == null || bVarC.f10141a != 2) ? -9223372036854775807L : bVarC.f10142b;
        return this.d.q(uri, j) && j != -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.source.b0
    public boolean b() {
        return this.j.j();
    }

    public void b0() {
        if (this.n.isEmpty()) {
            return;
        }
        com.google.android.exoplayer2.source.hls.d dVar = (com.google.android.exoplayer2.source.hls.d) com.google.common.collect.b0.g(this.n);
        int iC = this.d.c(dVar);
        if (iC == 1) {
            dVar.v();
        } else if (iC == 2 && !this.T && this.j.j()) {
            this.j.f();
        }
    }

    @Override // com.google.android.exoplayer2.source.b0
    public long c() {
        if (P()) {
            return this.Q;
        }
        if (this.T) {
            return Long.MIN_VALUE;
        }
        return K().h;
    }

    public long d(long j, td3 td3Var) {
        return this.d.b(j, td3Var);
    }

    public void d0(xy3[] xy3VarArr, int i, int... iArr) {
        this.I = E(xy3VarArr);
        this.J = new HashSet();
        for (int i2 : iArr) {
            this.J.add(this.I.b(i2));
        }
        this.L = i;
        Handler handler = this.r;
        final b bVar = this.f9798c;
        Objects.requireNonNull(bVar);
        handler.post(new Runnable() { // from class: ud1
            @Override // java.lang.Runnable
            public final void run() {
                bVar.onPrepared();
            }
        });
        l0();
    }

    @Override // com.google.android.exoplayer2.source.b0
    public boolean e(long j) {
        List<com.google.android.exoplayer2.source.hls.d> listEmptyList;
        long jMax;
        if (this.T || this.j.j() || this.j.i()) {
            return false;
        }
        if (P()) {
            listEmptyList = Collections.emptyList();
            jMax = this.Q;
            for (d dVar : this.v) {
                dVar.b0(this.Q);
            }
        } else {
            listEmptyList = this.o;
            com.google.android.exoplayer2.source.hls.d dVarK = K();
            jMax = dVarK.h() ? dVarK.h : Math.max(this.P, dVarK.g);
        }
        List<com.google.android.exoplayer2.source.hls.d> list = listEmptyList;
        long j2 = jMax;
        this.m.a();
        this.d.e(j, j2, list, this.D || !list.isEmpty(), this.m);
        b.C0429b c0429b = this.m;
        boolean z = c0429b.f9779b;
        qw qwVar = c0429b.f9778a;
        Uri uri = c0429b.f9780c;
        if (z) {
            this.Q = -9223372036854775807L;
            this.T = true;
            return true;
        }
        if (qwVar == null) {
            if (uri != null) {
                this.f9798c.i(uri);
            }
            return false;
        }
        if (O(qwVar)) {
            N((com.google.android.exoplayer2.source.hls.d) qwVar);
        }
        this.u = qwVar;
        this.k.A(new sv1(qwVar.f25726a, qwVar.f25727b, this.j.n(qwVar, this, this.i.b(qwVar.f25728c))), qwVar.f25728c, this.f9797b, qwVar.d, qwVar.e, qwVar.f, qwVar.g, qwVar.h);
        return true;
    }

    public int e0(int i, w11 w11Var, DecoderInputBuffer decoderInputBuffer, int i2) {
        if (P()) {
            return -3;
        }
        int i3 = 0;
        if (!this.n.isEmpty()) {
            int i4 = 0;
            while (i4 < this.n.size() - 1 && I(this.n.get(i4))) {
                i4++;
            }
            p54.Q0(this.n, 0, i4);
            com.google.android.exoplayer2.source.hls.d dVar = this.n.get(0);
            v0 v0Var = dVar.d;
            if (!v0Var.equals(this.G)) {
                this.k.i(this.f9797b, v0Var, dVar.e, dVar.f, dVar.g);
            }
            this.G = v0Var;
        }
        if (!this.n.isEmpty() && !this.n.get(0).q()) {
            return -3;
        }
        int iS = this.v[i].S(w11Var, decoderInputBuffer, i2, this.T);
        if (iS == -5) {
            v0 v0VarK = (v0) mf.e(w11Var.f27270b);
            if (i == this.B) {
                int iQ = this.v[i].Q();
                while (i3 < this.n.size() && this.n.get(i3).k != iQ) {
                    i3++;
                }
                v0VarK = v0VarK.k(i3 < this.n.size() ? this.n.get(i3).d : (v0) mf.e(this.F));
            }
            w11Var.f27270b = v0VarK;
        }
        return iS;
    }

    @Override // defpackage.ps0
    public cz3 f(int i, int i2) {
        cz3 cz3VarD;
        if (!Y.contains(Integer.valueOf(i2))) {
            int i3 = 0;
            while (true) {
                cz3[] cz3VarArr = this.v;
                if (i3 >= cz3VarArr.length) {
                    cz3VarD = null;
                    break;
                }
                if (this.w[i3] == i) {
                    cz3VarD = cz3VarArr[i3];
                    break;
                }
                i3++;
            }
        } else {
            cz3VarD = L(i, i2);
        }
        if (cz3VarD == null) {
            if (this.U) {
                return C(i, i2);
            }
            cz3VarD = D(i, i2);
        }
        if (i2 != 5) {
            return cz3VarD;
        }
        if (this.z == null) {
            this.z = new c(cz3VarD, this.l);
        }
        return this.z;
    }

    public void f0() {
        if (this.D) {
            for (d dVar : this.v) {
                dVar.R();
            }
        }
        this.j.m(this);
        this.r.removeCallbacksAndMessages(null);
        this.H = true;
        this.s.clear();
    }

    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.use(jadx.core.dex.instructions.args.RegisterArg)" because "ssaVar" is null
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:506)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:509)
        */
    @Override // com.google.android.exoplayer2.source.b0
    public long g() {
        /*
            r7 = this;
            boolean r0 = r7.T
            if (r0 == 0) goto L7
            r0 = -9223372036854775808
            return r0
        L7:
            boolean r0 = r7.P()
            if (r0 == 0) goto L10
            long r0 = r7.Q
            return r0
        L10:
            long r0 = r7.P
            com.google.android.exoplayer2.source.hls.d r2 = r7.K()
            boolean r3 = r2.h()
            if (r3 == 0) goto L1d
            goto L36
        L1d:
            java.util.ArrayList<com.google.android.exoplayer2.source.hls.d> r2 = r7.n
            int r2 = r2.size()
            r3 = 1
            if (r2 <= r3) goto L35
            java.util.ArrayList<com.google.android.exoplayer2.source.hls.d> r2 = r7.n
            int r3 = r2.size()
            int r3 = r3 + (-2)
            java.lang.Object r2 = r2.get(r3)
            com.google.android.exoplayer2.source.hls.d r2 = (com.google.android.exoplayer2.source.hls.d) r2
            goto L36
        L35:
            r2 = 0
        L36:
            if (r2 == 0) goto L3e
            long r2 = r2.h
            long r0 = java.lang.Math.max(r0, r2)
        L3e:
            boolean r2 = r7.C
            if (r2 == 0) goto L55
            com.google.android.exoplayer2.source.hls.i$d[] r2 = r7.v
            int r3 = r2.length
            r4 = 0
        L46:
            if (r4 >= r3) goto L55
            r5 = r2[r4]
            long r5 = r5.z()
            long r0 = java.lang.Math.max(r0, r5)
            int r4 = r4 + 1
            goto L46
        L55:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.hls.i.g():long");
    }

    @Override // com.google.android.exoplayer2.source.b0
    public void h(long j) {
        if (this.j.i() || P()) {
            return;
        }
        if (this.j.j()) {
            mf.e(this.u);
            if (this.d.v(j, this.u, this.o)) {
                this.j.f();
                return;
            }
            return;
        }
        int size = this.o.size();
        while (size > 0 && this.d.c(this.o.get(size - 1)) == 2) {
            size--;
        }
        if (size < this.o.size()) {
            G(size);
        }
        int iH = this.d.h(j, this.o);
        if (iH < this.n.size()) {
            G(iH);
        }
    }

    public boolean i0(long j, boolean z) {
        this.P = j;
        if (P()) {
            this.Q = j;
            return true;
        }
        if (this.C && !z && h0(j)) {
            return false;
        }
        this.Q = j;
        this.T = false;
        this.n.clear();
        if (this.j.j()) {
            if (this.C) {
                for (d dVar : this.v) {
                    dVar.r();
                }
            }
            this.j.f();
        } else {
            this.j.g();
            g0();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean j0(bs0[] bs0VarArr, boolean[] zArr, nb3[] nb3VarArr, boolean[] zArr2, long j, boolean z) {
        boolean z2;
        x();
        int i = this.E;
        int i2 = 0;
        for (int i3 = 0; i3 < bs0VarArr.length; i3++) {
            f fVar = (f) nb3VarArr[i3];
            if (fVar != null && (bs0VarArr[i3] == null || !zArr[i3])) {
                this.E--;
                fVar.d();
                nb3VarArr[i3] = null;
            }
        }
        boolean z3 = z || (!this.S ? j == this.P : i != 0);
        bs0 bs0VarK = this.d.k();
        boolean z4 = z3;
        bs0 bs0Var = bs0VarK;
        for (int i4 = 0; i4 < bs0VarArr.length; i4++) {
            bs0 bs0Var2 = bs0VarArr[i4];
            if (bs0Var2 != null) {
                int iC = this.I.c(bs0Var2.d());
                if (iC == this.L) {
                    this.d.u(bs0Var2);
                    bs0Var = bs0Var2;
                }
                if (nb3VarArr[i4] == null) {
                    this.E++;
                    f fVar2 = new f(this, iC);
                    nb3VarArr[i4] = fVar2;
                    zArr2[i4] = true;
                    if (this.K != null) {
                        fVar2.b();
                        if (!z4) {
                            d dVar = this.v[this.K[iC]];
                            z4 = (dVar.Z(j, true) || dVar.C() == 0) ? false : true;
                        }
                    }
                }
            }
        }
        if (this.E == 0) {
            this.d.r();
            this.G = null;
            this.R = true;
            this.n.clear();
            if (this.j.j()) {
                if (this.C) {
                    d[] dVarArr = this.v;
                    int length = dVarArr.length;
                    while (i2 < length) {
                        dVarArr[i2].r();
                        i2++;
                    }
                }
                this.j.f();
            } else {
                g0();
            }
        } else if (this.n.isEmpty() || p54.c(bs0Var, bs0VarK)) {
            z2 = z;
            if (z4) {
                i0(j, z2);
                while (i2 < nb3VarArr.length) {
                    if (nb3VarArr[i2] != null) {
                        zArr2[i2] = true;
                    }
                    i2++;
                }
            }
        } else if (!this.S) {
            long j2 = j < 0 ? -j : 0L;
            com.google.android.exoplayer2.source.hls.d dVarK = K();
            bs0Var.m(j, j2, -9223372036854775807L, this.o, this.d.a(dVarK, j));
            boolean z5 = bs0Var.r() != this.d.j().d(dVarK.d);
            if (z5) {
                this.R = true;
                z2 = true;
                z4 = true;
            }
            if (z4) {
            }
        }
        q0(nb3VarArr);
        this.S = true;
        return z4;
    }

    public void k0(@Nullable DrmInitData drmInitData) {
        if (p54.c(this.W, drmInitData)) {
            return;
        }
        this.W = drmInitData;
        int i = 0;
        while (true) {
            d[] dVarArr = this.v;
            if (i >= dVarArr.length) {
                return;
            }
            if (this.O[i]) {
                dVarArr[i].i0(drmInitData);
            }
            i++;
        }
    }

    public void m0(boolean z) {
        this.d.t(z);
    }

    public void n0(long j) {
        if (this.V != j) {
            this.V = j;
            for (d dVar : this.v) {
                dVar.a0(j);
            }
        }
    }

    public int o0(int i, long j) {
        if (P()) {
            return 0;
        }
        d dVar = this.v[i];
        int iE = dVar.E(j, this.T);
        com.google.android.exoplayer2.source.hls.d dVar2 = (com.google.android.exoplayer2.source.hls.d) com.google.common.collect.b0.h(this.n, null);
        if (dVar2 != null && !dVar2.q()) {
            iE = Math.min(iE, dVar2.m(i) - dVar.C());
        }
        dVar.e0(iE);
        return iE;
    }

    @Override // defpackage.ps0
    public void p(sd3 sd3Var) {
    }

    public void p0(int i) {
        x();
        mf.e(this.K);
        int i2 = this.K[i];
        mf.g(this.N[i2]);
        this.N[i2] = false;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.f
    public void q() {
        for (d dVar : this.v) {
            dVar.T();
        }
    }

    public void r() throws IOException {
        U();
        if (this.T && !this.D) {
            throw ParserException.createForMalformedContainer("Loading finished before preparation is complete.", null);
        }
    }

    @Override // defpackage.ps0
    public void s() {
        this.U = true;
        this.r.post(this.q);
    }

    public zy3 t() {
        x();
        return this.I;
    }

    public void u(long j, boolean z) {
        if (!this.C || P()) {
            return;
        }
        int length = this.v.length;
        for (int i = 0; i < length; i++) {
            this.v[i].q(j, z, this.N[i]);
        }
    }

    public int y(int i) {
        x();
        mf.e(this.K);
        int i2 = this.K[i];
        if (i2 == -1) {
            return this.J.contains(this.I.b(i)) ? -3 : -2;
        }
        boolean[] zArr = this.N;
        if (zArr[i2]) {
            return -2;
        }
        zArr[i2] = true;
        return i2;
    }
}
