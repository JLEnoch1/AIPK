package defpackage;

import android.net.Uri;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.ParserException;
import defpackage.c14;
import defpackage.sd3;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class b14 implements ns0 {
    public static final ts0 t = new ts0() { // from class: a14
        @Override // defpackage.ts0
        public /* synthetic */ ns0[] a(Uri uri, Map map) {
            return ss0.a(this, uri, map);
        }

        @Override // defpackage.ts0
        public final ns0[] b() {
            return b14.w();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<wx3> f1980c;
    private final cq2 d;
    private final SparseIntArray e;
    private final c14.c f;
    private final SparseArray<c14> g;
    private final SparseBooleanArray h;
    private final SparseBooleanArray i;
    private final z04 j;
    private y04 k;
    private ps0 l;
    private int m;
    private boolean n;
    private boolean o;
    private boolean p;

    @Nullable
    private c14 q;
    private int r;
    private int s;

    private class a implements od3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final bq2 f1981a = new bq2(new byte[4]);

        public a() {
        }

        @Override // defpackage.od3
        public void a(cq2 cq2Var) {
            if (cq2Var.F() == 0 && (cq2Var.F() & 128) != 0) {
                cq2Var.T(6);
                int iA = cq2Var.a() / 4;
                for (int i = 0; i < iA; i++) {
                    cq2Var.i(this.f1981a, 4);
                    int iH = this.f1981a.h(16);
                    this.f1981a.r(3);
                    if (iH == 0) {
                        this.f1981a.r(13);
                    } else {
                        int iH2 = this.f1981a.h(13);
                        if (b14.this.g.get(iH2) == null) {
                            b14.this.g.put(iH2, new pd3(b14.this.new b(iH2)));
                            b14.k(b14.this);
                        }
                    }
                }
                if (b14.this.f1978a != 2) {
                    b14.this.g.remove(0);
                }
            }
        }

        @Override // defpackage.od3
        public void b(wx3 wx3Var, ps0 ps0Var, c14.d dVar) {
        }
    }

    private class b implements od3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final bq2 f1983a = new bq2(new byte[5]);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SparseArray<c14> f1984b = new SparseArray<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final SparseIntArray f1985c = new SparseIntArray();
        private final int d;

        public b(int i) {
            this.d = i;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0056  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x005d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private c14.b c(cq2 cq2Var, int i) {
            int iF = cq2Var.f();
            int i2 = i + iF;
            int i3 = -1;
            String strTrim = null;
            ArrayList arrayList = null;
            while (cq2Var.f() < i2) {
                int iF2 = cq2Var.F();
                int iF3 = cq2Var.f() + cq2Var.F();
                if (iF3 > i2) {
                    break;
                }
                if (iF2 == 5) {
                    long jH = cq2Var.H();
                    if (jH == 1094921523) {
                        i3 = 129;
                    } else if (jH == 1161904947) {
                        i3 = MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET;
                    } else if (jH == 1094921524) {
                        i3 = MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DASH_ABR;
                    } else if (jH == 1212503619) {
                        i3 = 36;
                    }
                } else if (iF2 != 106) {
                    if (iF2 != 122) {
                        if (iF2 == 127) {
                            if (cq2Var.F() == 21) {
                            }
                        } else if (iF2 == 123) {
                            i3 = MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_END_TIME;
                        } else if (iF2 == 10) {
                            strTrim = cq2Var.C(3).trim();
                        } else if (iF2 == 89) {
                            ArrayList arrayList2 = new ArrayList();
                            while (cq2Var.f() < iF3) {
                                String strTrim2 = cq2Var.C(3).trim();
                                int iF4 = cq2Var.F();
                                byte[] bArr = new byte[4];
                                cq2Var.j(bArr, 0, 4);
                                arrayList2.add(new c14.a(strTrim2, iF4, bArr));
                            }
                            arrayList = arrayList2;
                            i3 = 89;
                        } else if (iF2 == 111) {
                            i3 = 257;
                        }
                    }
                }
                cq2Var.T(iF3 - cq2Var.f());
            }
            cq2Var.S(i2);
            return new c14.b(i3, strTrim, arrayList, Arrays.copyOfRange(cq2Var.e(), iF, i2));
        }

        @Override // defpackage.od3
        public void a(cq2 cq2Var) {
            wx3 wx3Var;
            if (cq2Var.F() != 2) {
                return;
            }
            if (b14.this.f1978a == 1 || b14.this.f1978a == 2 || b14.this.m == 1) {
                wx3Var = (wx3) b14.this.f1980c.get(0);
            } else {
                wx3Var = new wx3(((wx3) b14.this.f1980c.get(0)).c());
                b14.this.f1980c.add(wx3Var);
            }
            if ((cq2Var.F() & 128) == 0) {
                return;
            }
            cq2Var.T(1);
            int iL = cq2Var.L();
            int i = 3;
            cq2Var.T(3);
            cq2Var.i(this.f1983a, 2);
            this.f1983a.r(3);
            int i2 = 13;
            b14.this.s = this.f1983a.h(13);
            cq2Var.i(this.f1983a, 2);
            int i3 = 4;
            this.f1983a.r(4);
            cq2Var.T(this.f1983a.h(12));
            if (b14.this.f1978a == 2 && b14.this.q == null) {
                c14.b bVar = new c14.b(21, null, null, p54.f);
                b14 b14Var = b14.this;
                b14Var.q = b14Var.f.b(21, bVar);
                if (b14.this.q != null) {
                    b14.this.q.b(wx3Var, b14.this.l, new c14.d(iL, 21, 8192));
                }
            }
            this.f1984b.clear();
            this.f1985c.clear();
            int iA = cq2Var.a();
            while (iA > 0) {
                cq2Var.i(this.f1983a, 5);
                int iH = this.f1983a.h(8);
                this.f1983a.r(i);
                int iH2 = this.f1983a.h(i2);
                this.f1983a.r(i3);
                int iH3 = this.f1983a.h(12);
                c14.b bVarC = c(cq2Var, iH3);
                if (iH == 6 || iH == 5) {
                    iH = bVarC.f2369a;
                }
                iA -= iH3 + 5;
                int i4 = b14.this.f1978a == 2 ? iH : iH2;
                if (!b14.this.h.get(i4)) {
                    c14 c14VarB = (b14.this.f1978a == 2 && iH == 21) ? b14.this.q : b14.this.f.b(iH, bVarC);
                    if (b14.this.f1978a != 2 || iH2 < this.f1985c.get(i4, 8192)) {
                        this.f1985c.put(i4, iH2);
                        this.f1984b.put(i4, c14VarB);
                    }
                }
                i = 3;
                i3 = 4;
                i2 = 13;
            }
            int size = this.f1985c.size();
            for (int i5 = 0; i5 < size; i5++) {
                int iKeyAt = this.f1985c.keyAt(i5);
                int iValueAt = this.f1985c.valueAt(i5);
                b14.this.h.put(iKeyAt, true);
                b14.this.i.put(iValueAt, true);
                c14 c14VarValueAt = this.f1984b.valueAt(i5);
                if (c14VarValueAt != null) {
                    if (c14VarValueAt != b14.this.q) {
                        c14VarValueAt.b(wx3Var, b14.this.l, new c14.d(iL, iKeyAt, 8192));
                    }
                    b14.this.g.put(iValueAt, c14VarValueAt);
                }
            }
            if (b14.this.f1978a == 2) {
                if (b14.this.n) {
                    return;
                }
                b14.this.l.s();
                b14.this.m = 0;
                b14.this.n = true;
                return;
            }
            b14.this.g.remove(this.d);
            b14 b14Var2 = b14.this;
            b14Var2.m = b14Var2.f1978a == 1 ? 0 : b14.this.m - 1;
            if (b14.this.m == 0) {
                b14.this.l.s();
                b14.this.n = true;
            }
        }

        @Override // defpackage.od3
        public void b(wx3 wx3Var, ps0 ps0Var, c14.d dVar) {
        }
    }

    public b14() {
        this(0);
    }

    static /* synthetic */ int k(b14 b14Var) {
        int i = b14Var.m;
        b14Var.m = i + 1;
        return i;
    }

    private boolean u(os0 os0Var) throws IOException {
        byte[] bArrE = this.d.e();
        if (9400 - this.d.f() < 188) {
            int iA = this.d.a();
            if (iA > 0) {
                System.arraycopy(bArrE, this.d.f(), bArrE, 0, iA);
            }
            this.d.Q(bArrE, iA);
        }
        while (this.d.a() < 188) {
            int iG = this.d.g();
            int i = os0Var.read(bArrE, iG, 9400 - iG);
            if (i == -1) {
                return false;
            }
            this.d.R(iG + i);
        }
        return true;
    }

    private int v() throws ParserException {
        int iF = this.d.f();
        int iG = this.d.g();
        int iA = d14.a(this.d.e(), iF, iG);
        this.d.S(iA);
        int i = iA + 188;
        if (i > iG) {
            int i2 = this.r + (iA - iF);
            this.r = i2;
            if (this.f1978a == 2 && i2 > 376) {
                throw ParserException.createForMalformedContainer("Cannot find sync byte. Most likely not a Transport Stream.", null);
            }
        } else {
            this.r = 0;
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ns0[] w() {
        return new ns0[]{new b14()};
    }

    private void x(long j) {
        if (this.o) {
            return;
        }
        this.o = true;
        if (this.j.b() == -9223372036854775807L) {
            this.l.p(new sd3.b(this.j.b()));
            return;
        }
        y04 y04Var = new y04(this.j.c(), this.j.b(), j, this.s, this.f1979b);
        this.k = y04Var;
        this.l.p(y04Var.b());
    }

    private void y() {
        this.h.clear();
        this.g.clear();
        SparseArray<c14> sparseArrayA = this.f.a();
        int size = sparseArrayA.size();
        for (int i = 0; i < size; i++) {
            this.g.put(sparseArrayA.keyAt(i), sparseArrayA.valueAt(i));
        }
        this.g.put(0, new pd3(new a()));
        this.q = null;
    }

    private boolean z(int i) {
        return this.f1978a == 2 || this.n || !this.i.get(i, false);
    }

    @Override // defpackage.ns0
    public void a(long j, long j2) {
        y04 y04Var;
        mf.g(this.f1978a != 2);
        int size = this.f1980c.size();
        for (int i = 0; i < size; i++) {
            wx3 wx3Var = this.f1980c.get(i);
            boolean z = wx3Var.e() == -9223372036854775807L;
            if (!z) {
                long jC = wx3Var.c();
                z = (jC == -9223372036854775807L || jC == 0 || jC == j2) ? false : true;
            }
            if (z) {
                wx3Var.g(j2);
            }
        }
        if (j2 != 0 && (y04Var = this.k) != null) {
            y04Var.h(j2);
        }
        this.d.O(0);
        this.e.clear();
        for (int i2 = 0; i2 < this.g.size(); i2++) {
            this.g.valueAt(i2).c();
        }
        this.r = 0;
    }

    @Override // defpackage.ns0
    public void c(ps0 ps0Var) {
        this.l = ps0Var;
    }

    @Override // defpackage.ns0
    public int d(os0 os0Var, my2 my2Var) throws IOException {
        long length = os0Var.getLength();
        if (this.n) {
            if (((length == -1 || this.f1978a == 2) ? false : true) && !this.j.d()) {
                return this.j.e(os0Var, my2Var, this.s);
            }
            x(length);
            if (this.p) {
                this.p = false;
                a(0L, 0L);
                if (os0Var.getPosition() != 0) {
                    my2Var.f24436a = 0L;
                    return 1;
                }
            }
            y04 y04Var = this.k;
            if (y04Var != null && y04Var.d()) {
                return this.k.c(os0Var, my2Var);
            }
        }
        if (!u(os0Var)) {
            return -1;
        }
        int iV = v();
        int iG = this.d.g();
        if (iV > iG) {
            return 0;
        }
        int iO = this.d.o();
        if ((8388608 & iO) != 0) {
            this.d.S(iV);
            return 0;
        }
        int i = ((4194304 & iO) != 0 ? 1 : 0) | 0;
        int i2 = (2096896 & iO) >> 8;
        boolean z = (iO & 32) != 0;
        c14 c14Var = (iO & 16) != 0 ? this.g.get(i2) : null;
        if (c14Var == null) {
            this.d.S(iV);
            return 0;
        }
        if (this.f1978a != 2) {
            int i3 = iO & 15;
            int i4 = this.e.get(i2, i3 - 1);
            this.e.put(i2, i3);
            if (i4 == i3) {
                this.d.S(iV);
                return 0;
            }
            if (i3 != ((i4 + 1) & 15)) {
                c14Var.c();
            }
        }
        if (z) {
            int iF = this.d.F();
            i |= (this.d.F() & 64) != 0 ? 2 : 0;
            this.d.T(iF - 1);
        }
        boolean z2 = this.n;
        if (z(i2)) {
            this.d.R(iV);
            c14Var.a(this.d, i);
            this.d.R(iG);
        }
        if (this.f1978a != 2 && !z2 && this.n && length != -1) {
            this.p = true;
        }
        this.d.S(iV);
        return 0;
    }

    @Override // defpackage.ns0
    public boolean e(os0 os0Var) throws IOException {
        boolean z;
        byte[] bArrE = this.d.e();
        os0Var.o(bArrE, 0, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_PARAMS);
        for (int i = 0; i < 188; i++) {
            int i2 = 0;
            while (true) {
                if (i2 >= 5) {
                    z = true;
                    break;
                }
                if (bArrE[(i2 * 188) + i] != 71) {
                    z = false;
                    break;
                }
                i2++;
            }
            if (z) {
                os0Var.m(i);
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ns0
    public void release() {
    }

    public b14(int i) {
        this(1, i, 112800);
    }

    public b14(int i, int i2, int i3) {
        this(i, new wx3(0L), new ch0(i2), i3);
    }

    public b14(int i, wx3 wx3Var, c14.c cVar) {
        this(i, wx3Var, cVar, 112800);
    }

    public b14(int i, wx3 wx3Var, c14.c cVar, int i2) {
        this.f = (c14.c) mf.e(cVar);
        this.f1979b = i2;
        this.f1978a = i;
        if (i != 1 && i != 2) {
            ArrayList arrayList = new ArrayList();
            this.f1980c = arrayList;
            arrayList.add(wx3Var);
        } else {
            this.f1980c = Collections.singletonList(wx3Var);
        }
        this.d = new cq2(new byte[AVMDLDataLoader.KeyIsIgnorePlayInfo], 0);
        this.h = new SparseBooleanArray();
        this.i = new SparseBooleanArray();
        this.g = new SparseArray<>();
        this.e = new SparseIntArray();
        this.j = new z04(i2);
        this.l = ps0.d0;
        this.s = -1;
        y();
    }
}
